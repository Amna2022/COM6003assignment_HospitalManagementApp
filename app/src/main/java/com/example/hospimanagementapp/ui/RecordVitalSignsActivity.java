package com.example.hospimanagementapp.ui;

import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hospimanagementapp.R;
import com.example.hospimanagementapp.data.AppDatabase;
import com.example.hospimanagementapp.data.dao.VitalSignDao;
import com.example.hospimanagementapp.data.entities.VitalSign;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * RecordVitalSignsActivity
 * - Patient NHS
 * - Temperature
 * - Heart rate
 * - Blood pressure
 * Saves values into Room (vital_signs table).
 */
public class RecordVitalSignsActivity extends AppCompatActivity {

    private EditText edtPatientNhs;
    private EditText edtTemp;
    private EditText edtHeartRate;
    private EditText edtBP;
    private Button btnSubmitVitals;

    private VitalSignDao vitalSignDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_record_vitals);

        // DAO from Room
        vitalSignDao = AppDatabase.getInstance(this).vitalSignDao();

        // UI views
        edtPatientNhs = findViewById(R.id.edtPatientNhs);
        edtTemp = findViewById(R.id.edtTemp);
        edtHeartRate = findViewById(R.id.edtHeartRate);
        edtBP = findViewById(R.id.edtBP);
        btnSubmitVitals = findViewById(R.id.btnSubmitVitals);

        // Optional: pre-fill NHS if passed from another screen
        String nhsFromIntent = getIntent().getStringExtra("patient_nhs");
        if (nhsFromIntent != null && !nhsFromIntent.isEmpty()) {
            edtPatientNhs.setText(nhsFromIntent);
        }

        btnSubmitVitals.setOnClickListener(v -> saveVitals());
    }

    // Read input, validate, and save to database
    private void saveVitals() {
        String nhs = edtPatientNhs.getText().toString().trim();
        String tempStr = edtTemp.getText().toString().trim();
        String hrStr = edtHeartRate.getText().toString().trim();
        String bpStr = edtBP.getText().toString().trim();

        // NHS required
        if (nhs.isEmpty()) {
            edtPatientNhs.setError("NHS required");
            return;
        }
        if (!nhs.matches("\\d{10}")) {
            edtPatientNhs.setError("NHS must be 10 digits");
            return;
        }

        if (tempStr.isEmpty()) {
            edtTemp.setError("Temperature required");
            return;
        }
        if (hrStr.isEmpty()) {
            edtHeartRate.setError("Heart rate required");
            return;
        }
        if (bpStr.isEmpty()) {
            edtBP.setError("Blood pressure required");
            return;
        }

        float temp;
        int hr;

        try {
            temp = Float.parseFloat(tempStr);
        } catch (NumberFormatException e) {
            edtTemp.setError("Invalid temperature");
            return;
        }

        try {
            hr = Integer.parseInt(hrStr);
        } catch (NumberFormatException e) {
            edtHeartRate.setError("Invalid heart rate");
            return;
        }

        // Expect format "120/80"
        String[] parts = bpStr.split("/");
        if (parts.length != 2) {
            edtBP.setError("Use format 120/80");
            return;
        }

        int systolic;
        int diastolic;
        try {
            systolic = Integer.parseInt(parts[0].trim());
            diastolic = Integer.parseInt(parts[1].trim());
        } catch (NumberFormatException e) {
            edtBP.setError("Invalid blood pressure numbers");
            return;
        }

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
                .format(new Date());

        // Build entity
        VitalSign vital = new VitalSign();
        vital.setPatientNhs(nhs);   // <-- now linked to a patient
        vital.setTemperature(temp);
        vital.setHeartRate(hr);
        vital.setSystolic(systolic);
        vital.setDiastolic(diastolic);
        vital.setSpo2(0);           // not collected in this screen
        vital.setTimestamp(timestamp);

        AsyncTask.execute(() -> {
            long id = vitalSignDao.insertVitalSign(vital);

            runOnUiThread(() -> {
                if (id > 0) {
                    Toast.makeText(this, "Vital signs saved", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Save failed", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}
