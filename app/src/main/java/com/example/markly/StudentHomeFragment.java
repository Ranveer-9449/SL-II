package com.example.markly;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class StudentHomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_student_home, container, false);

        com.example.markly.data.SessionManager session = new com.example.markly.data.SessionManager(requireContext());
        com.example.markly.data.DatabaseHelper db = new com.example.markly.data.DatabaseHelper(requireContext());

        android.widget.TextView tvGreeting = view.findViewById(R.id.greeting_text);
        if (tvGreeting != null) {
            String firstName = session.getName().split(" ")[0];
            tvGreeting.setText("Hello, " + firstName + " \uD83D\uDC4B");
        }

        // Fetch Attendance stats
        int totalHeld = db.getStudentTotalClassesHeld(session.getEmail());
        int totalPresent = db.getStudentTotalClassesAttended(session.getEmail());
        int totalAbsent = totalHeld - totalPresent;
        int percentage = totalHeld == 0 ? 0 : (int) (((double) totalPresent / totalHeld) * 100);

        android.widget.TextView tvProgressPercent = view.findViewById(R.id.tv_progress_percent);
        android.widget.TextView tvPresentDays = view.findViewById(R.id.tv_present_days);
        android.widget.TextView tvAbsentDays = view.findViewById(R.id.tv_absent_days);
        android.widget.TextView tvTotalDays = view.findViewById(R.id.tv_total_days);
        com.google.android.material.progressindicator.CircularProgressIndicator progress = view.findViewById(R.id.progress_overall);

        if (tvProgressPercent != null) tvProgressPercent.setText(percentage + "%");
        if (progress != null) progress.setProgress(percentage);
        if (tvPresentDays != null) tvPresentDays.setText(totalPresent + " classes");
        if (tvAbsentDays != null) tvAbsentDays.setText(totalAbsent + " classes");
        if (tvTotalDays != null) tvTotalDays.setText(totalHeld + " classes");

        // Quick Action: Subject Details
        View cardSubjectDetails = view.findViewById(R.id.card_subject_details);
        if (cardSubjectDetails != null) {
            cardSubjectDetails.setOnClickListener(v -> navigateToTab(R.id.nav_subjects));
        }

        // Quick Action: Leave Request
        View cardLeaveRequest = view.findViewById(R.id.card_leave_request);
        if (cardLeaveRequest != null) {
            cardLeaveRequest.setOnClickListener(v -> {
                if (getActivity() instanceof MainActivity) {
                    ((MainActivity) getActivity()).openLeaveRequest();
                }
            });
        }

        // Quick Action: Holiday Calendar
        View cardHolidayCalendar = view.findViewById(R.id.card_holiday_calendar);
        if (cardHolidayCalendar != null) {
            cardHolidayCalendar.setOnClickListener(v -> navigateToTab(R.id.nav_holidays));
        }

        // View All subjects link
        View tvViewAll = view.findViewById(R.id.tv_view_all);
        if (tvViewAll != null) {
            tvViewAll.setOnClickListener(v -> navigateToTab(R.id.nav_subjects));
        }

        // My Leave Requests
        androidx.recyclerview.widget.RecyclerView rvLeaves = view.findViewById(R.id.rv_student_leaves);
        if (rvLeaves != null) {
            android.database.Cursor cursor = db.getStudentLeaveRequests(session.getEmail());
            java.util.List<com.example.markly.models.LeaveRequest> requests = new java.util.ArrayList<>();
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(0);
                    String date = cursor.getString(2);
                    String reason = cursor.getString(3);
                    String type = cursor.getString(4);
                    String status = cursor.getString(5);
                    requests.add(new com.example.markly.models.LeaveRequest(id, session.getName(), date, type, reason, status));
                } while (cursor.moveToNext());
                cursor.close();
            }
            com.example.markly.adapters.LeaveRequestAdapter leaveAdapter = new com.example.markly.adapters.LeaveRequestAdapter(requests, false);
            rvLeaves.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(getContext()));
            rvLeaves.setAdapter(leaveAdapter);
            rvLeaves.setNestedScrollingEnabled(false);
        }

        return view;
    }

    private void navigateToTab(int tabId) {
        if (getActivity() != null) {
            BottomNavigationView bottomNav = getActivity().findViewById(R.id.bottom_navigation);
            if (bottomNav != null) {
                bottomNav.setSelectedItemId(tabId);
            }
        }
    }
}