package org.example.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Day {
    private final LocalDate date;
    private final List<Slot> slotList;

    public static final int MAX_SLOTS = 14;
    public static final int START_TIME = 9;
    public static final int END_TIME = 16;

    public Day(LocalDate date) {
        this.date = date;
        this.slotList= setSlot();
    }

    private List<Slot> setSlot(){
        LocalTime st= LocalTime.of(START_TIME, 0);
        List<Slot> tmp= new ArrayList<>();
        for(int i=0; i<MAX_SLOTS; i++){
            tmp.add(new Slot(Integer.toString(i+1), st, st.plusMinutes(30)));
            st= st.plusMinutes(30);
        }
        return tmp;
    }

    public LocalDate getDate() {
        return date;
    }

    public List<Slot> getSlotList() {
        return slotList;
    }
}
