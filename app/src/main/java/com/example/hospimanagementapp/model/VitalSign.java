// VitalSign.java
package com.example.hospimanagementapp.model;

// one vital sign record for one patient
public class VitalSign {

    private String patientId;      // which patient
    private float temperature;     // temp in Celsius
    private int heartRate;         // beats per minute
    private String bloodPressure;  // e.g. "120/80"
    private long timestamp;        // time when recorded

    // make new vital sign record
    public VitalSign(String patientId,
                     float temperature,
                     int heartRate,
                     String bloodPressure,
                     long timestamp) {
        this.patientId = patientId;
        this.temperature = temperature;
        this.heartRate = heartRate;
        this.bloodPressure = bloodPressure;
        this.timestamp = timestamp;
    }

    public String getPatientId() {
        return patientId;
    }

    public float getTemperature() {
        return temperature;
    }

    public int getHeartRate() {
        return heartRate;
    }

    public String getBloodPressure() {
        return bloodPressure;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
