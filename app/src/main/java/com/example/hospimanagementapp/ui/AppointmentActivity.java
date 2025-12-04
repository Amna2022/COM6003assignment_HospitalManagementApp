package com.example.hospimanagementapp.ui;

import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hospimanagementapp.R;
import com.example.hospimanagementapp.data.AppDatabase;
import com.example.hospimanagementapp.data.dao.AppointmentDao;
import com.example.hospimanagementapp.data.entities.Appointment;

import java.util.List;

/**
 * AppointmentActivity
 * - Saves date + time + notes to Room database.
 * - Shows all saved appointments in a simple text list.
 */
public class AppointmentActivity extends AppCompatActivity {

    private EditText etAppointmentDate;
    private EditText etAppointmentTime;
    private EditText etAppointmentNotes;
    private Button btnSaveAppointment;
    private TextView tvAppointmentList;

    private AppointmentDao appointmentDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointment);

        // DAO from database
        appointmentDao = AppDatabase.getInstance(this).appointmentDao();

        // UI items
        etAppointmentDate = findViewById(R.id.etAppointmentDate);
        etAppointmentTime = findViewById(R.id.etAppointmentTime);
        etAppointmentNotes = findViewById(R.id.etAppointmentNotes);
        btnSaveAppointment = findViewById(R.id.btnSaveAppointment);
        tvAppointmentList = findViewById(R.id.tvAppointmentList);

        // Load existing appointments when screen opens
        loadAppointments();

        // Save button
        btnSaveAppointment.setOnClickListener(v -> saveAppointment());
    }

    // Read input and save to DB
    private void saveAppointment() {
        String date = etAppointmentDate.getText().toString().trim();
        String time = etAppointmentTime.getText().toString().trim();
        String notes = etAppointmentNotes.getText().toString().trim();

        if (date.isEmpty()) {
            etAppointmentDate.setError("Date required");
            return;
        }
        if (time.isEmpty()) {
            etAppointmentTime.setError("Time required");
            return;
        }

        // Combine date + time
        String dateTime = date + " " + time;

        // Create an appointment object
        Appointment appointment = new Appointment();
        appointment.setDateTime(dateTime);
        appointment.setNotes(notes);

        // Insert on background thread
        AsyncTask.execute(() -> {
            long id = appointmentDao.insertAppointment(appointment);

            runOnUiThread(() -> {
                if (id > 0) {
                    Toast.makeText(this, "Appointment saved", Toast.LENGTH_SHORT).show();
                    etAppointmentNotes.setText("");
                    // Reload list after saving
                    loadAppointments();
                } else {
                    Toast.makeText(this, "Save failed", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    // Load all appointments and show them in the TextView
    private void loadAppointments() {
        AsyncTask.execute(() -> {
            List<Appointment> appointments = appointmentDao.getAllAppointments();

            StringBuilder builder = new StringBuilder();

            if (appointments.isEmpty()) {
                builder.append("No appointments yet.");
            } else {
                for (Appointment app : appointments) {
                    builder.append("- ")
                            .append(app.getDateTime());

                    String n = app.getNotes();
                    if (n != null && !n.isEmpty()) {
                        builder.append(" | Notes: ").append(n);
                    }
                    builder.append("\n");
                }
            }

            runOnUiThread(() -> tvAppointmentList.setText(builder.toString()));
        });
    }
}
