package com.example.hospimanagementapp.data.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.hospimanagementapp.data.dao.PatientDao;
import com.example.hospimanagementapp.data.entities.Patient;

/**
 * Main Room database for the Hospital app.
 */
@Database(
        entities = { Patient.class },   // IMPORTANT: includes Patient
        version = 1,
        exportSchema = false
)
public abstract class HospiDatabase extends RoomDatabase {

    public abstract PatientDao patientDao();

    private static volatile HospiDatabase INSTANCE;

    public static HospiDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (HospiDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    HospiDatabase.class,
                                    "hospi_db"
                            )
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
