package com.example.hospimanagementapp.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.hospimanagementapp.data.entities.Patient;

import java.util.List;

@Dao
public interface PatientDao {

    @Insert
    long insertPatient(Patient patient);

    @Update
    void updatePatient(Patient patient);

    /**
     * Get a patient by NHS number using the actual column name in the table.
     */
    @Query("SELECT * FROM patients WHERE nhs_number = :nhsNumber LIMIT 1")
    Patient getPatientByNhs(String nhsNumber);

    /**
     * Get all patients ordered by the real column name 'full_name'.
     */
    @Query("SELECT * FROM patients ORDER BY full_name ASC")
    List<Patient> getAllPatients();
}
