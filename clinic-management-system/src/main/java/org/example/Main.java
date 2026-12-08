package org.example;

import org.example.entities.Slot;
import org.example.service.ClinicService;

import java.time.LocalDate;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String args[]){
        Repository repository= new Repository();
        ClinicService clinicService= new ClinicService(repository);

        clinicService.openClinic();
//        System.out.println("Today date: "+ LocalDate.now());
//        clinicService.addDay(LocalDate.now())
        List<Slot> availSlots=  clinicService.findSlots(LocalDate.now());
        for(int i=0; i<availSlots.size(); i++){
            System.out.println("Slot number: "+ availSlots.get(i).getId()+" Start: "+ availSlots.get(i).getSt()+ " end: "+availSlots.get(i).getEn());
        }
    }
}