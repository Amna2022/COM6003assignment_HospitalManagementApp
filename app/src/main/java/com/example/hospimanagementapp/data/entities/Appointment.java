package com.example.hospimanagementapp.data.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Appointment entity for Room.
 */
@Entity(tableName = "appointments")
public class Appointment {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private long id;

    @ColumnInfo(name = "patient_nhs")
    private String patientNhs;          // optional for now

    @ColumnInfo(name = "date_time")
    private String dateTime;            // "2025-12-03 14:30"

    @ColumnInfo(name = "practitioner_name")
    private String practitionerName;    // optional for now

    @ColumnInfo(name = "practitioner_role")
    private String practitionerRole;    // optional for now

    @ColumnInfo(name = "notes")
    private String notes;               // notes from the form

    // Getters and setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getPatientNhs() { return patientNhs; }
    public void setPatientNhs(String patientNhs) { this.patientNhs = patientNhs; }

    public String getDateTime() { return dateTime; }
    public void setDateTime(String dateTime) { this.dateTime = dateTime; }

    public String getPractitionerName() { return practitionerName; }
    public void setPractitionerName(String practitionerName) { this.practitionerName = practitionerName; }

    public String getPractitionerRole() { return practitionerRole; }
    public void setPractitionerRole(String practitionerRole) { this.practitionerRole = practitionerRole; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
