package org.example.service;

import org.example.Repository;
import org.example.entities.Day;
import org.example.entities.Doctor;
import org.example.entities.Slot;
import org.example.entities.SlotType;

import java.time.LocalDate;
import java.util.List;

public class ClinicService {
    Repository repository;

    public ClinicService(Repository repository){
        this.repository= repository;
    }

    public void openClinic(){
        System.out.println("Clinic is Open from "+ Day.START_TIME +" till "+Day.END_TIME + " in the evening");
        LocalDate date= LocalDate.now();
        repository.addDay(date);
    }

    public void addDoctor(Doctor doctor){
        repository.addDoctor(doctor);
    }

    public List<Slot> findSlots(LocalDate date){
        Day day = repository.getDay(date);
        if(day==null){
            day = repository.addDay(date);
        }
        List<Slot> slots= day.getSlotList();
        return slots.stream()
                .filter(s-> s.getSlotType().equals(SlotType.AVAILABLE))
                .toList();
    }

//    public Day addDay(LocalDate date){
//        repository.addDay(date);
//    }
}
