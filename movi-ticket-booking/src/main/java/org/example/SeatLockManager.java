package org.example;

import org.example.entities.Seat;
import org.example.entities.Show;
import org.example.enums.SeatStatus;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class SeatLockManager {
    private final Map<Show, Map<Seat, String>> lockedSeats = new ConcurrentHashMap<>();
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    private static final long LOCK_TIMEOUTS_MS = 500;

    public void lockSeats(Show show, List<Seat> seats, String userId){
        synchronized (show){
            for(Seat seat: seats){
                if(!seat.getSeatStatus().equals(SeatStatus.AVAILABLE)){
                    System.out.println("Seat "+ seat.getId()+ " is not available");
                    return;
                }
            }
            for(Seat seat: seats){
                seat.setSeatStatus(SeatStatus.BOOKED);
            }

            lockedSeats.computeIfAbsent(show, k-> new ConcurrentHashMap<>());
            for(Seat seat: seats){
                lockedSeats.get(show).put(seat, userId);
            }

            scheduler.schedule(()-> unlockSeats(show, seats, userId), LOCK_TIMEOUTS_MS, TimeUnit.MILLISECONDS);
            System.out.println("Locked Seats: "+ seats.stream().map(Seat::getId).toList() + " for user "+ userId);
        }
    }

    public void unlockSeats(Show show, List<Seat> seats, String userId) {
        synchronized (show) {
            Map<Seat, String> showLocks = lockedSeats.get(show);

            if (showLocks == null) {
                return;
            }

            for (Seat seat : seats) {
                if (userId.equals(showLocks.get(seat))
                        && seat.getSeatStatus() == SeatStatus.LOCKED) {
                    showLocks.remove(seat);
                    seat.setSeatStatus(SeatStatus.AVAILABLE);
                }
            }

            if (showLocks.isEmpty()) {
                lockedSeats.remove(show);
            }
        }
    }

    public void shutdown(){
        System.out.println("Shutting down SeatLockProvider scheduler.");
        scheduler.shutdown();
        try {
            if(!scheduler.awaitTermination(5, TimeUnit.SECONDS)){
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e){
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
