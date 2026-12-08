package org.example.entities;

public class Booking {
    private final String id;
    private final User user;
    private final Doctor doctor;
    private BookingStatus bookingStatus;
    //fee calculation

    public Booking(String id, User user, Doctor doctor) {
        this.id = id;
        this.user = user;
        this.doctor = doctor;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
}
