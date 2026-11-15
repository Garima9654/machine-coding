package org.example;

import org.example.entities.*;
import org.example.strategy.payment.PaymentStrategy;
import org.example.strategy.pricing.PricingStrategy;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class MovieBookingRepo {
    private static volatile MovieBookingRepo instance;

    private final Map<String, City> cities;
    private final Map<String, Cinema> cinemas;
    private final Map<String, Movie> movies;
    private final Map<String, User> users;
    private final Map<String, Show> shows;

    private final SeatLockManager seatLockManager;
    private final BookingManager bookingManager;

    public MovieBookingRepo(){
        cities = new ConcurrentHashMap<>();
        cinemas = new ConcurrentHashMap<>();
        movies = new ConcurrentHashMap<>();
        users = new ConcurrentHashMap<>();
        shows = new ConcurrentHashMap<>();

        this.seatLockManager = new SeatLockManager();
        this.bookingManager = new BookingManager(seatLockManager);
    }

    public static  MovieBookingRepo getInstance(){
        if(instance == null){
            synchronized (MovieBookingRepo.class){
                if (instance==null){
                    instance = new MovieBookingRepo();
                }
            }
        }
        return instance;
    }

    public BookingManager getBookingManager(){
        return bookingManager;
    }

    public City addCity(String id, String name){
        City city = new City(id, name);
        cities.put(city.getId(), city);
        return city;
    }

    public Cinema addCinema(String id, String name, String cityId, List<Screen> screens){
        City city = cities.get(cityId);
        Cinema cinema = new Cinema(id, name, city, screens);
        cinemas.put(cinema.getId(), cinema);
        return cinema;
    }

    public void addMovie(Movie movie){
        movies.put(movie.getId(), movie);
    }

    public Show addShow(String id, Movie movie, Screen screen, LocalDateTime startTime, PricingStrategy pricingStrategy) {
        Show show = new Show(id, startTime, pricingStrategy, movie, screen);
        shows.put(show.getId(), show);
        return show;
    }

    public User createUser(String name, String email) {
        User user = new User(name, email);
        users.put(user.getId(), user);
        return user;
    }

    public Optional<Booking> bookTickets(String userId, String showId, List<Seat> desiredSeats, PaymentStrategy paymentStrategy){
        return bookingManager.createBooking(users.get(userId), shows.get(showId), desiredSeats, paymentStrategy);
    }

    public List<Show> findShows(String movieTitle, String cityName){
        List<Show> result= new ArrayList<>();
        shows.values().stream().
                filter(show -> show.getMovie().getTitle().equals(movieTitle))
                .filter(show -> {
                    Cinema cinema = findCinemaForShow(show);
                    return cinema!=null && cinema.getCity().equals(cityName);
                })
                .forEach(result::add);
        return result;
    }

    private Cinema findCinemaForShow(Show show){
        return cinemas.values().stream()
                .filter(cinema -> cinema.getScreens().contains(show.getScreen()))
                .findFirst()
                .orElse(null);
    }

    public void shutdown() {
        this.seatLockManager.shutdown();
        System.out.println("MovieTicketBookingSystem has been shut down.");
    }
}
