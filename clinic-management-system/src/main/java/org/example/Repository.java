package org.example;

import org.example.entities.Booking;
import org.example.entities.Day;
import org.example.entities.Doctor;
import org.example.service.ClinicService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Repository {
    private Map<ClinicService, Booking> usersBooking;
    private List<ClinicService> listOfUSers;
    private List<Doctor> doctors;
    private Map<String, Doctor> docWithSpecialization;
    private List<Booking> totalBookings;
    private Map<LocalDate, Day> days;

    public Repository(){
        usersBooking= new HashMap<>();
        listOfUSers= new ArrayList<>();
        doctors= new ArrayList<>();
        docWithSpecialization= new HashMap<>();
        totalBookings= new ArrayList<>();
        days = new HashMap<>();
    }

    public Day addDay(LocalDate date){
        Day day = new Day(date);
        days.putIfAbsent(day.getDate(), day);
        return day;
    }

    public void addDoctor(Doctor doctor){
        doctors.add(doctor);
        docWithSpecialization.putIfAbsent(doctor.getSpecialization(), doctor);
    }

    public Day getDay(LocalDate date){
        return days.getOrDefault(date, null);
    }
}
