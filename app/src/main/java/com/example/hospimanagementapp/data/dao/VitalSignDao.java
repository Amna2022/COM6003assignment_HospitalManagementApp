package com.example.hospimanagementapp.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.hospimanagementapp.data.entities.VitalSign;

import java.util.List;

/**
 * VitalSign DAO
 * Database operations for the vital_signs table.
 */
@Dao
public interface VitalSignDao {

    // Insert one record of vital signs
    @Insert
    long insertVitalSign(VitalSign vitalSign);

    // Get all vital signs for a given patient NHS (latest last)
    @Query("SELECT * FROM vital_signs WHERE patient_nhs = :nhs ORDER BY id ASC")
    List<VitalSign> getVitalSignsForPatient(String nhs);
}
