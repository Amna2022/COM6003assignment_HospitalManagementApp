package com.example.hospimanagementapp.data.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * VitalSign entity for Room database.
 * Stores basic vital signs for a patient.
 */
@Entity(tableName = "vital_signs")
public class VitalSign {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private long id;

    @ColumnInfo(name = "patient_nhs")
    private String patientNhs;   // NHS number of the patient

    @ColumnInfo(name = "temperature")
    private float temperature;   // in Celsius

    @ColumnInfo(name = "heart_rate")
    private int heartRate;       // beats per minute

    @ColumnInfo(name = "systolic")
    private int systolic;        // top blood pressure

    @ColumnInfo(name = "diastolic")
    private int diastolic;       // bottom blood pressure

    @ColumnInfo(name = "spo2")
    private int spo2;            // oxygen saturation %

    @ColumnInfo(name = "timestamp")
    private String timestamp;    // when it was recorded (string for simplicity)

    // Getters and setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getPatientNhs() { return patientNhs; }
    public void setPatientNhs(String patientNhs) { this.patientNhs = patientNhs; }

    public float getTemperature() { return temperature; }
    public void setTemperature(float temperature) { this.temperature = temperature; }

    public int getHeartRate() { return heartRate; }
    public void setHeartRate(int heartRate) { this.heartRate = heartRate; }

    public int getSystolic() { return systolic; }
    public void setSystolic(int systolic) { this.systolic = systolic; }

    public int getDiastolic() { return diastolic; }
    public void setDiastolic(int diastolic) { this.diastolic = diastolic; }

    public int getSpo2() { return spo2; }
    public void setSpo2(int spo2) { this.spo2 = spo2; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}
