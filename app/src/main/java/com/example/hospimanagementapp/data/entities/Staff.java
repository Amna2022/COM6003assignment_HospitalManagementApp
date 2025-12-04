package com.example.hospimanagementapp.data.entities;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "staff",
        indices = { @Index(value = {"email"}, unique = true) }
)
public class Staff {

    @PrimaryKey(autoGenerate = true)
    public long id;

    @NonNull
    @ColumnInfo(name = "full_name")
    public String fullName;

    @NonNull
    public String email;

    @NonNull
    public String role;   // مثلا: ADMIN أو NURSE

    @NonNull
    public String pin;    // أو password لو اللاب كدا

    public Staff(@NonNull String fullName,
                 @NonNull String email,
                 @NonNull String role,
                 @NonNull String pin) {
        this.fullName = fullName;
        this.email = email;
        this.role = role;
        this.pin = pin;
    }
}



