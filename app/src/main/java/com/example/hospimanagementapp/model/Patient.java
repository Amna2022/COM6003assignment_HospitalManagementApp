// Patient.java
package com.example.hospimanagementapp.model;

import java.util.List;

// one patient data
public class Patient {

    private String id;                  // patient id
    private String name;                // patient name
    private int age;                    // patient age

    private String nhsNumber;         // sensitive NHS number

    private List<String> conditions;    // health problems
    private List<String> allergies;     // allergies list
    private List<String> medications;   // medicines list

    // make new patient
    public Patient(String id,
                   String name,
                   int age,
                   String nhsNumber,
                   List<String> conditions,
                   List<String> allergies,
                   List<String> medications) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.nhsNumber = nhsNumber;
        this.conditions = conditions;
        this.allergies = allergies;
        this.medications = medications;
    }

    // getters for lab

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getNhsNumber() {
        return nhsNumber;
    }


    public List<String> getConditions() {
        return conditions;
    }

    public List<String> getAllergies() {
        return allergies;
    }

    public List<String> getMedications() {
        return medications;
    }
    public String getFullName() { return name;
    }

}
