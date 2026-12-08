package org.example.entities;

public class Doctor {
    private final String id;
    private final String name;
    private final String specialization;

    public Doctor(String id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }
}
