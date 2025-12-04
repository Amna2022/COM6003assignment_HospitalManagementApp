package com.example.hospimanagementapp.data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.example.hospimanagementapp.model.Patient;

/*
    Lab 4 Notes:
    - This repository keeps patient data in memory only (no real database).
    - NHS number is added as a sensitive field.
    - In a real app, NHS number should be encrypted before storage.
    - For this lab it is enough to show how it would be used and stored.
*/
public class PatientRepository {

    // In-memory list of patients (cleared when app closes)
    private static final List<Patient> PATIENTS = new ArrayList<>();

    // Initial dummy patients (for testing only)
    static {
        PATIENTS.add(new Patient(
                "1",
                "Hana John",
                30,
                "1234567890",              // NHS number
                new ArrayList<>(),         // conditions
                new ArrayList<>(),         // allergies
                new ArrayList<>()          // medications
        ));

        PATIENTS.add(new Patient(
                "2",
                "Eyad Osman",
                45,
                "9988776655",              // NHS number
                new ArrayList<>(),
                new ArrayList<>(),
                new ArrayList<>()
        ));
    }

    // Get all patients (read-only)
    public static List<Patient> getAllPatients() {
        return Collections.unmodifiableList(PATIENTS);
    }

    // Get patient by ID
    public static Patient getPatient(String patientId) {
        for (Patient p : PATIENTS) {
            if (p.getId().equals(patientId)) {
                return p;
            }
        }
        return null;
    }

    // Add a new patient
    public static void addPatient(Patient patient) {
        if (patient == null) {
            return;
        }

        /*
            Lab 4:
            - In a real app, NHS number would be encrypted here before saving.
            - Input validation also happens in the UI layer (registration screen).
        */
        PATIENTS.add(patient);
    }
}
