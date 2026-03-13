package com.example.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 1;
    private String name = "Vasavi";
    private String gender = "Female";

    @Autowired
    private Certification certification;

    public void display() {
        System.out.println("Student Details");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);

        System.out.println("\nCertification Details");
        System.out.println("Certification ID: " + certification.getId());
        System.out.println("Certification Name: " + certification.getName());
        System.out.println("Completion Date: " + certification.getDateOfCompletion());
    }
}
