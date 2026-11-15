package org.example;

import org.example.entities.*;
import org.example.enums.SeatStatus;
import org.example.enums.SeatType;
import org.example.observer.UserObserver;
import org.example.strategy.payment.CreditCardPaymentStrategy;
import org.example.strategy.pricing.WeekdayPricingStrategy;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MovieBookingRepo service = MovieBookingRepo.getInstance();

        City nyc = service.addCity("city1", "New York");
        City la = service.addCity("city2", "Los Angeles");

        Movie matrix = new Movie("M1", "The Matrix", 120);
        Movie avengers = new Movie("M2", "Avengers: Endgame", 170);
        service.addMovie(matrix);
        service.addMovie(avengers);

        Screen screen1 = new Screen("S1");

        for(int i=1; i<=10; i++){
            screen1.addSeat(new Seat("A", i, 1, i<=5 ? SeatType.NORMAL: SeatType.PREMIUM));
            screen1.addSeat(new Seat("B", i, 2, i<=5 ? SeatType.NORMAL: SeatType.PREMIUM));
        }

        Cinema amcNYC = service.addCinema("cinema1", "AMC Times Square", nyc.getId(), List.of(screen1));

        Show matrixShow = service.addShow("show1", matrix, screen1, LocalDateTime.now().plusHours(2), new WeekdayPricingStrategy());
        Show avengersShow = service.addShow("show2", avengers, screen1, LocalDateTime.now().plusHours(5), new WeekdayPricingStrategy());

        User alice = service.createUser("Alice", "alice@gmail.com");
        UserObserver aliceObserver = new UserObserver(alice);
        avengers.addObserver(aliceObserver);

        System.out.println("\n--- Notifying Observers about Movie Release ---");
        avengers.notifyObservers();

        System.out.println("\n--- Alice's Booking Flow ---");
        String cityName = "New York";
        String movieTitle = "Avengers: Endgame";

        List<Show> availableShows = service.findShows(movieTitle, cityName);
        if(availableShows.isEmpty()){
            System.out.println("No shows found for " + movieTitle + " in " + cityName);
            return;
        }

        Show selectedShow = availableShows.get(0);

        List<Seat> availableSeats = selectedShow.getScreen().getSeats()
                .stream().filter(seat -> seat.getSeatStatus().equals(SeatStatus.AVAILABLE))
                .toList();

        System.out.printf("Available seats for '%s' at %s: %s%n",
                selectedShow.getMovie().getTitle(),
                selectedShow.getStartTime(),
                availableSeats.stream().map(Seat::getId).collect(Collectors.toList()));

        List<Seat> desiredSeats = List.of(availableSeats.get(2), availableSeats.get(3));
        System.out.println("Alice selects seats: " + desiredSeats.stream().map(Seat::getId).toList());

        Optional<Booking> bookingOpt = service.bookTickets(
                alice.getId(),
                selectedShow.getId(),
                desiredSeats,
                new CreditCardPaymentStrategy("1234-5678-9876-5432", "123")
        );

        if (bookingOpt.isPresent()) {
            Booking booking = bookingOpt.get();
            System.out.println("\n--- Booking Successful! ---");
            System.out.println("Booking ID: " + booking.getId());
            System.out.println("User: " + booking.getUser().getName());
            System.out.println("Movie: " + booking.getShow().getMovie().getTitle());
            System.out.println("Seats: " + booking.getSeatList().stream().map(Seat::getId).toList());
            System.out.println("Total Amount: $" + booking.getPaymentAmount());
            System.out.println("Payment Status: " + booking.getPayment().getPaymentStatus());
        } else {
            System.out.println("Booking failed.");
        }

        System.out.println("\nSeat status after Alice's booking:");
        desiredSeats.forEach(seat -> System.out.printf("Seat %s status: %s%n", seat.getId(), seat.getSeatStatus()));

        service.shutdown();
    }
}