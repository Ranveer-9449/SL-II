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