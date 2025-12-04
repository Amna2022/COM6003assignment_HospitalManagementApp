package com.example.hospimanagementapp.ui.patient;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hospimanagementapp.R;
import com.example.hospimanagementapp.model.Patient;

import java.util.List;


// adapter for patient list
public class PatientAdapter extends RecyclerView.Adapter<PatientAdapter.PatientViewHolder> {

    public interface OnPatientClickListener {
        void onPatientClick(Patient patient);
    }

    private List<Patient> patients;                  // current page data
    private OnPatientClickListener clickListener;    // click callback

    public PatientAdapter(List<Patient> patients,
                          OnPatientClickListener clickListener) {
        this.patients = patients;
        this.clickListener = clickListener;
    }

    @NonNull
    @Override
    public PatientViewHolder onCreateViewHolder(@NonNull ViewGroup parent,
                                                int viewType) {
        // inflate row layout
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_patient, parent, false);
        return new PatientViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PatientViewHolder holder,
                                 int position) {
        // get one patient
        Patient patient = patients.get(position);

        // set text
        holder.txtName.setText(patient.getName());
        holder.txtId.setText(patient.getId());

        // handle click
        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onPatientClick(patient);
            }
        });
    }

    @Override
    public int getItemCount() {
        return patients.size();
    }

    // holds views for one row
    static class PatientViewHolder extends RecyclerView.ViewHolder {

        TextView txtName;
        TextView txtId;

        public PatientViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtPatientNameRow);
            txtId = itemView.findViewById(R.id.txtPatientIdRow);
        }
    }
}
