package org.example.entities;

import org.example.strategy.pricing.PricingStrategy;

import java.time.LocalDateTime;
import java.util.UUID;

public class Show {
    private final String id;
    private final LocalDateTime startTime;
    private final PricingStrategy pricingStrategy;
    private final Movie movie;
    private final Screen screen;

    public Show(String id,LocalDateTime startTime, PricingStrategy pricingStrategy, Movie movie, Screen screen) {
        this.id = id;
        this.startTime = startTime;
        this.pricingStrategy = pricingStrategy;
        this.movie = movie;
        this.screen = screen;
    }

    public String getId() {
        return id;
    }

    public Movie getMovie() {
        return movie;
    }

    public Screen getScreen() {
        return screen;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public PricingStrategy getPricingStrategy() {
        return pricingStrategy;
    }
//    private pricing strategy

}
