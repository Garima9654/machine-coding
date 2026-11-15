package org.example;

import org.example.entities.*;
import org.example.enums.PaymentStatus;
import org.example.strategy.payment.PaymentStrategy;

import java.util.List;
import java.util.Optional;

public class BookingManager {
    private final SeatLockManager seatLockManager;

    public BookingManager(SeatLockManager seatLockManager){
        this.seatLockManager= seatLockManager;
    }

    public Optional<Booking> createBooking(User user, Show show, List<Seat> seats, PaymentStrategy paymentStrategy){
        seatLockManager.lockSeats(show, seats, user.getId());
        double totalAmount = show.getPricingStrategy().calculatePrice(seats);
        Payment payment = paymentStrategy.pay(totalAmount);

        if(payment.getPaymentStatus().equals(PaymentStatus.SUCCESS)){
            Booking booking = new Booking.BookingBuilder().
                    setUser(user).setShow(show).setPayment(payment)
                    .setPaymentAmount(totalAmount).build();
            booking.confirmBooking();
            seatLockManager.unlockSeats(show, seats, user.getId());
            return Optional.of(booking);
        }
        else{
            System.out.println("Payment failed. Please try again.");
            seatLockManager.unlockSeats(show, seats, user.getId());
            return Optional.empty();
        }
    }
}
