package com.example.hospimanagementapp.ui;

import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hospimanagementapp.R;
import com.example.hospimanagementapp.data.AppDatabase;
import com.example.hospimanagementapp.data.dao.PatientDao;
import com.example.hospimanagementapp.data.entities.Patient;
import com.example.hospimanagementapp.data.PatientRepository;

import java.util.ArrayList;

/*
 * PatientRegistrationActivity
 * - Saves patient into Room + in-memory repository.
 * - Now includes gender selection.
 */
public class PatientRegistrationActivity extends AppCompatActivity {

    private EditText etPatientName;
    private EditText etNhsNumber;
    private Spinner spGender;
    private Button btnSavePatient;

    private PatientDao patientDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_registration);

        patientDao = AppDatabase.getInstance(this).patientDao();

        etPatientName = findViewById(R.id.etPatientName);
        etNhsNumber = findViewById(R.id.etNhsNumber);
        spGender = findViewById(R.id.spGender);
        btnSavePatient = findViewById(R.id.btnSavePatient);

        // Fill gender spinner
        ArrayAdapter<CharSequence> genderAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.gender_options,
                android.R.layout.simple_spinner_item
        );
        genderAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spGender.setAdapter(genderAdapter);

        btnSavePatient.setOnClickListener(v -> savePatient());
    }

    private void savePatient() {
        String name = etPatientName.getText().toString().trim();
        String nhs = etNhsNumber.getText().toString().trim();
        String gender = spGender.getSelectedItem().toString();

        if (name.isEmpty()) {
            etPatientName.setError("Name required");
            return;
        }

        if (nhs.isEmpty()) {
            etNhsNumber.setError("NHS required");
            return;
        }

        if (!nhs.matches("\\d{10}")) {
            etNhsNumber.setError("NHS must be 10 digits");
            return;
        }

        int age = 0;          // not collected in this form
        String condition = ""; // optional notes

        // 1) Save into ROOM (entities.Patient)
        Patient roomPatient = new Patient(name, nhs, age, gender, condition);

        AsyncTask.execute(() -> {
            long id = patientDao.insertPatient(roomPatient);

            // 2) Also add into UI Repository (model.Patient)
            com.example.hospimanagementapp.model.Patient uiPatient =
                    new com.example.hospimanagementapp.model.Patient(
                            String.valueOf(System.currentTimeMillis()),
                            name,
                            age,
                            nhs,
                            new ArrayList<>(),   // conditions
                            new ArrayList<>(),   // allergies
                            new ArrayList<>()    // medications
                    );

            PatientRepository.addPatient(uiPatient);

            runOnUiThread(() -> {
                if (id > 0) {
                    Toast.makeText(this, "Patient saved", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Save failed", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}
