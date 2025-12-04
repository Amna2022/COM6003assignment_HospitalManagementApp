package com.example.hospimanagementapp.data.entities;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/**
 * Patient Entity
 * This class represents a patient in the Room database.
 * The table name is "patients" and NHS number must be unique.
 */
@Entity(
        tableName = "patients",
        indices = {
                @Index(value = {"nhs_number"}, unique = true)   // NHS number cannot repeat
        }
)
public class Patient {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private long id;   // Auto-generated patient ID

    @NonNull
    @ColumnInfo(name = "full_name")
    private String fullName;   // Patient full name

    @NonNull
    @ColumnInfo(name = "nhs_number")
    private String nhsNumber;  // Unique 10-digit NHS number

    @ColumnInfo(name = "age")
    private int age;   // Patient age

    @NonNull
    @ColumnInfo(name = "gender")
    private String gender;   // Patient gender (Male, Female, Other)

    @ColumnInfo(name = "condition_desc")
    private String condition;   // Optional medical condition / notes


    // ----------------------------------------------------
    // Constructors
    // ----------------------------------------------------

    @Ignore
    public Patient() {
        // Empty constructor used by Room when reading data
    }

    public Patient(@NonNull String fullName,
                   @NonNull String nhsNumber,
                   int age,
                   @NonNull String gender,
                   String condition) {

        this.fullName = fullName;
        this.nhsNumber = nhsNumber;
        this.age = age;
        this.gender = gender;
        this.condition = condition;
    }


    // ----------------------------------------------------
    // Getters and Setters (Room needs these to access data)
    // ----------------------------------------------------

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;   // Room sets this automatically after insert
    }

    @NonNull
    public String getFullName() {
        return fullName;
    }

    public void setFullName(@NonNull String fullName) {
        this.fullName = fullName;
    }

    @NonNull
    public String getNhsNumber() {
        return nhsNumber;
    }

    public void setNhsNumber(@NonNull String nhsNumber) {
        this.nhsNumber = nhsNumber;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @NonNull
    public String getGender() {
        return gender;
    }

    public void setGender(@NonNull String gender) {
        this.gender = gender;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }
}
