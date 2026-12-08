package org.example.entities;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class Slot {
    private final String id;
    private final LocalTime st;
    private final LocalTime en;
    private SlotType slotType;

    public Slot(String id, LocalTime st, LocalTime en) {
        this.id = id;
        this.st = st;
        this.en = en;
        this.slotType= SlotType.AVAILABLE;
    }

    public String getId() {
        return id;
    }

    public LocalTime getSt() {
        return st;
    }

    public LocalTime getEn() {
        return en;
    }

    public SlotType getSlotType() {
        return slotType;
    }

    public void setSlotType(SlotType slotType) {
        this.slotType = slotType;
    }
}
