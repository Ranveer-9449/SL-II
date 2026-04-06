package com.example.markly;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.markly.adapters.StudentAttendanceAdapter;
import com.example.markly.data.DataProvider;
import com.example.markly.models.Student;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AttendanceManagementActivity extends AppCompatActivity {

    private StudentAttendanceAdapter adapter;
    private TextView tvTotalCount, tvPresentCount, tvAbsentCount;
    private TextInputEditText etDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance_management);

        String subjectName = getIntent().getStringExtra("SUBJECT_NAME");
        String classInfo = getIntent().getStringExtra("CLASS_INFO");

        // Setup toolbar
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            if (subjectName != null) toolbar.setTitle(subjectName);
            if (classInfo != null) toolbar.setSubtitle(classInfo);
            toolbar.setNavigationOnClickListener(v -> onBackPressed());
        }

        // Setup date field
        etDate = findViewById(R.id.et_date);
        if (etDate != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
            etDate.setText(sdf.format(new Date()));
            etDate.setOnClickListener(v -> showDatePicker());
        }

        // Setup counters
        tvTotalCount = findViewById(R.id.tv_total_students);
        tvPresentCount = findViewById(R.id.tv_present_students);
        tvAbsentCount = findViewById(R.id.tv_absent_students);

        // Setup student list
        RecyclerView rvStudents = findViewById(R.id.rv_students);
        List<Student> students = DataProvider.getStudentsForClass(subjectName != null ? subjectName : "");

        adapter = new StudentAttendanceAdapter(students);
        adapter.setOnAttendanceChangedListener((presentCount, absentCount, unmarkedCount) -> {
            updateCounters(students.size(), presentCount, absentCount);
        });

        if (rvStudents != null) {
            rvStudents.setLayoutManager(new LinearLayoutManager(this));
            rvStudents.setAdapter(adapter);
        }

        // Initial counter update
        updateCounters(students.size(), 0, 0);

        // Mark All Present
        MaterialButton btnMarkAll = findViewById(R.id.btn_mark_all_present);
        if (btnMarkAll != null) {
            btnMarkAll.setOnClickListener(v -> {
                adapter.markAllPresent();
                Snackbar.make(v, "All students marked as Present", Snackbar.LENGTH_SHORT)
                        .setBackgroundTint(getResources().getColor(R.color.secondary, null))
                        .show();
            });
        }

        // Submit Attendance
        MaterialButton btnSubmit = findViewById(R.id.btn_submit_attendance);
        if (btnSubmit != null) {
            btnSubmit.setOnClickListener(v -> {
                if (adapter.getUnmarkedCount() > 0) {
                    new AlertDialog.Builder(this)
                            .setTitle("Unmarked Students")
                            .setMessage(adapter.getUnmarkedCount() + " student(s) have not been marked. Continue anyway?")
                            .setPositiveButton("Submit", (d, w) -> showSubmitConfirmation())
                            .setNegativeButton("Cancel", null)
                            .show();
                } else {
                    showSubmitConfirmation();
                }
            });
        }
    }

    private void showDatePicker() {
        MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Select Date")
                .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                .build();

        datePicker.addOnPositiveButtonClickListener(selection -> {
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
            String dateStr = sdf.format(new Date(selection));
            if (etDate != null) {
                etDate.setText(dateStr);
            }
        });

        datePicker.show(getSupportFragmentManager(), "DATE_PICKER");
    }

    private void showSubmitConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle("Submit Attendance")
                .setMessage("Are you sure you want to submit the attendance?\n\n" +
                        "✅ Present: " + adapter.getPresentCount() + "\n" +
                        "❌ Absent: " + adapter.getAbsentCount())
                .setPositiveButton("Confirm", (dialog, which) -> {
                    Toast.makeText(this, "✅ Attendance Submitted Successfully!", Toast.LENGTH_LONG).show();
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void updateCounters(int total, int present, int absent) {
        if (tvTotalCount != null) tvTotalCount.setText(String.valueOf(total));
        if (tvPresentCount != null) tvPresentCount.setText(String.valueOf(present));
        if (tvAbsentCount != null) tvAbsentCount.setText(String.valueOf(absent));
    }
}