package com.example.hospimanagementapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hospimanagementapp.ui.AdminLoginActivity;
import com.example.hospimanagementapp.ui.AppointmentActivity;
import com.example.hospimanagementapp.ui.PatientRegistrationActivity;
import com.example.hospimanagementapp.ui.RecordVitalSignsActivity;
import com.example.hospimanagementapp.ui.patient.PatientListActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnRegisterPatient;
    private Button btnAdminLogin;
    private Button btnAppointments;
    private Button btnOpenEhr;
    private Button btnRecordVitals;   // NEW
    private Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Match IDs from activity_main.xml
        btnRegisterPatient = findViewById(R.id.btnRegisterPatient);
        btnAdminLogin      = findViewById(R.id.btnAdminLogin);
        btnAppointments    = findViewById(R.id.btnAppointments);
        btnOpenEhr         = findViewById(R.id.btnOpenEhr);
        btnRecordVitals    = findViewById(R.id.btnRecordVitals);   // NEW
        btnLogout          = findViewById(R.id.btnLogout);

        // Register new patient
        btnRegisterPatient.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PatientRegistrationActivity.class);
            startActivity(intent);
        });

        // Admin login
        btnAdminLogin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdminLoginActivity.class);
            startActivity(intent);
        });

        // Appointments
        btnAppointments.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AppointmentActivity.class);
            startActivity(intent);
        });

        // Open EHR (patient list)
        btnOpenEhr.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PatientListActivity.class);
            startActivity(intent);
        });

        // Record vital signs
        if (btnRecordVitals != null) {
            btnRecordVitals.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, RecordVitalSignsActivity.class);
                startActivity(intent);
            });
        }

        // Logout (optional)
        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> recreate());
        }
    }
}
