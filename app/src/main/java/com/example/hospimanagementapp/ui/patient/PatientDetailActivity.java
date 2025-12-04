package com.example.hospimanagementapp.ui.patient;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hospimanagementapp.R;
import com.example.hospimanagementapp.data.AppDatabase;
import com.example.hospimanagementapp.data.PatientRepository;
import com.example.hospimanagementapp.data.dao.VitalSignDao;
import com.example.hospimanagementapp.data.entities.VitalSign;
import com.example.hospimanagementapp.model.Patient;
import com.example.hospimanagementapp.ui.RecordVitalSignsActivity;

import java.util.List;

/**
 * PatientDetailActivity
 * - Shows basic patient info (name, age, NHS).
 * - Shows vital signs history for this patient.
 * - Button to record new vital signs.
 */
public class PatientDetailActivity extends AppCompatActivity {

    private TextView tvPatientName;
    private TextView tvPatientAge;
    private TextView tvPatientNhs;
    private TextView tvVitalHistory;
    private Button btnRecordVitalsForPatient;

    private VitalSignDao vitalSignDao;
    private Patient currentPatient;  // selected patient

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_detail);

        // Get views
        tvPatientName = findViewById(R.id.tvPatientName);
        tvPatientAge = findViewById(R.id.tvPatientAge);
        tvPatientNhs = findViewById(R.id.tvPatientNhs);
        tvVitalHistory = findViewById(R.id.tvVitalHistory);
        btnRecordVitalsForPatient = findViewById(R.id.btnRecordVitalsForPatient);

        // DAO for vital signs
        vitalSignDao = AppDatabase.getInstance(this).vitalSignDao();

        // Get patient id from Intent
        String patientId = getIntent().getStringExtra("PATIENT_ID");
        if (patientId == null) {
            Toast.makeText(this, "No patient id provided", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Load patient from repository (in-memory)
        currentPatient = findPatientById(patientId);
        if (currentPatient == null) {
            Toast.makeText(this, "Patient not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Show basic info
        tvPatientName.setText(currentPatient.getFullName());
        tvPatientAge.setText("Age: " + currentPatient.getAge());
        tvPatientNhs.setText("NHS: " + currentPatient.getNhsNumber());

        // First load of vital history
        loadVitalHistory(currentPatient.getNhsNumber());

        // Button: record vitals for this patient
        btnRecordVitalsForPatient.setOnClickListener(v -> {
            Intent intent = new Intent(
                    PatientDetailActivity.this,
                    RecordVitalSignsActivity.class
            );
            // pass NHS so the vitals screen knows which patient
            intent.putExtra("patient_nhs", currentPatient.getNhsNumber());
            startActivity(intent);
        });
    }

    /**
     * When we come back to this screen (after recording vitals),
     * reload the history so the latest values show.
     */
    @Override
    protected void onResume() {
        super.onResume();
        if (currentPatient != null) {
            loadVitalHistory(currentPatient.getNhsNumber());
        }
    }

    // Find patient in in-memory repository by id
    private Patient findPatientById(String patientId) {
        for (Patient p : PatientRepository.getAllPatients()) {
            if (p.getId().equals(patientId)) {
                return p;
            }
        }
        return null;
    }

    // Load vital signs from Room and display them
    private void loadVitalHistory(String nhsNumber) {
        AsyncTask.execute(() -> {
            List<VitalSign> list = vitalSignDao.getVitalSignsForPatient(nhsNumber);

            StringBuilder builder = new StringBuilder();

            if (list.isEmpty()) {
                builder.append("No vital signs recorded yet.");
            } else {
                for (VitalSign v : list) {
                    builder.append("- ")
                            .append(v.getTimestamp())
                            .append(" | Temp: ").append(v.getTemperature())
                            .append("°C, HR: ").append(v.getHeartRate())
                            .append(" bpm, BP: ")
                            .append(v.getSystolic())
                            .append("/")
                            .append(v.getDiastolic())
                            .append("\n");
                }
            }

            runOnUiThread(() -> tvVitalHistory.setText(builder.toString()));
        });
    }
}
