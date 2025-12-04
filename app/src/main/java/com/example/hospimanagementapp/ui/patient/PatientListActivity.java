package com.example.hospimanagementapp.ui.patient;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hospimanagementapp.R;
import com.example.hospimanagementapp.data.PatientRepository;
import com.example.hospimanagementapp.model.Patient;

import java.util.ArrayList;
import java.util.List;

/**
 * PatientListActivity
 * - Shows a list of patients from PatientRepository.
 * - When you click a patient, opens PatientDetailActivity.
 */
public class PatientListActivity extends AppCompatActivity
        implements PatientAdapter.OnPatientClickListener {

    private static final int REQUEST_SCAN = 1001;   // request code (if you add scanner later)

    private RecyclerView recyclerView;
    private PatientAdapter adapter;
    private List<Patient> patients = new ArrayList<>();
    private Button btnScanCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_list);   // layout: activity_patient_list.xml

        recyclerView = findViewById(R.id.recyclerViewPatients);
        btnScanCard  = findViewById(R.id.btnScanCard);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PatientAdapter(patients, this);     // “this” = OnPatientClickListener
        recyclerView.setAdapter(adapter);

        loadPatients();

        btnScanCard.setOnClickListener(v -> {
            // later you can start a scanner Activity here
            Toast.makeText(
                    PatientListActivity.this,
                    "Scan card not implemented yet",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    private void loadPatients() {
        patients.clear();
        patients.addAll(PatientRepository.getAllPatients());
        adapter.notifyDataSetChanged();
    }

    /**
     * Called when a patient item is clicked in the list.
     * Now it opens PatientDetailActivity and sends the patient id.
     */
    @Override
    public void onPatientClick(Patient patient) {
        Intent intent = new Intent(this, PatientDetailActivity.class);
        intent.putExtra("PATIENT_ID", patient.getId());
        startActivity(intent);
    }
}
