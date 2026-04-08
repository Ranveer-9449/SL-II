package com.example.markly;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.markly.data.DataProvider;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class LeaveRequestFragment extends Fragment {

    private TextInputEditText etDate;
    private TextInputEditText etReason;
    private AutoCompleteTextView atvLeaveType;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_leave_request, container, false);

        etDate = view.findViewById(R.id.et_leave_date);
        etReason = view.findViewById(R.id.et_leave_reason);
        atvLeaveType = view.findViewById(R.id.atv_leave_type);

        // Setup leave type dropdown
        if (atvLeaveType != null) {
            String[] leaveTypes = DataProvider.getLeaveTypes();
            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    requireContext(),
                    android.R.layout.simple_dropdown_item_1line,
                    leaveTypes
            );
            atvLeaveType.setAdapter(adapter);
            atvLeaveType.setText(leaveTypes[0], false);
        }

        // Setup date picker
        if (etDate != null) {
            etDate.setOnClickListener(v -> showDatePicker());
        }

        // Setup submit button
        MaterialButton btnSubmit = view.findViewById(R.id.btn_submit_request);
        if (btnSubmit != null) {
            btnSubmit.setOnClickListener(v -> submitLeaveRequest(view));
        }

        return view;
    }

    private void showDatePicker() {
        MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Select Leave Date")
                .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                .build();

        datePicker.addOnPositiveButtonClickListener(selection -> {
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
            String dateStr = sdf.format(new Date(selection));
            if (etDate != null) {
                etDate.setText(dateStr);
            }
        });

        datePicker.show(getParentFragmentManager(), "DATE_PICKER");
    }

    private void submitLeaveRequest(View rootView) {
        String date = etDate != null ? etDate.getText().toString().trim() : "";
        String reason = etReason != null ? etReason.getText().toString().trim() : "";
        String leaveType = atvLeaveType != null ? atvLeaveType.getText().toString().trim() : "";

        if (date.isEmpty()) {
            Toast.makeText(getContext(), "Please select a date", Toast.LENGTH_SHORT).show();
            return;
        }
        if (reason.isEmpty()) {
            Toast.makeText(getContext(), "Please enter a reason", Toast.LENGTH_SHORT).show();
            return;
        }

        com.example.markly.data.DatabaseHelper db = new com.example.markly.data.DatabaseHelper(requireContext());
        com.example.markly.data.SessionManager session = new com.example.markly.data.SessionManager(requireContext());
        boolean success = db.submitLeaveRequest(session.getEmail(), date, reason, leaveType);

        if (success) {
            // Show success
            Snackbar.make(rootView, "✅ Leave Request Submitted Successfully!", Snackbar.LENGTH_LONG)
                    .setBackgroundTint(getResources().getColor(R.color.secondary, null))
                    .show();

            // Clear fields
            if (etDate != null) etDate.setText("");
            if (etReason != null) etReason.setText("");

            // Return to previous screen after a delay
            rootView.postDelayed(() -> {
                if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                    getParentFragmentManager().popBackStack();
                }
            }, 1500);
        } else {
            Toast.makeText(getContext(), "Failed to submit request", Toast.LENGTH_SHORT).show();
        }
    }
}