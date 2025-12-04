package com.example.hospimanagementapp.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.hospimanagementapp.data.dao.PatientDao;
import com.example.hospimanagementapp.data.dao.StaffDao;
import com.example.hospimanagementapp.data.dao.AppointmentDao;
import com.example.hospimanagementapp.data.dao.VitalSignDao;
import com.example.hospimanagementapp.data.entities.Patient;
import com.example.hospimanagementapp.data.entities.Staff;
import com.example.hospimanagementapp.data.entities.Appointment;
import com.example.hospimanagementapp.data.entities.VitalSign;

/**
 * AppDatabase
 * Main Room database for the app.
 */
@Database(
        entities = {
                Patient.class,
                Staff.class,
                Appointment.class,
                VitalSign.class   // NEW: vital signs table
        },
        version = 5,            // bump version (was 4 before)
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    public abstract PatientDao patientDao();
    public abstract StaffDao staffDao();
    public abstract AppointmentDao appointmentDao();
    public abstract VitalSignDao vitalSignDao();

    private static AppDatabase INSTANCE;

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "hospital_db"
                            )
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
