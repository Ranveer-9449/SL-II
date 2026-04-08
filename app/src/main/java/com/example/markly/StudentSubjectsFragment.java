package com.example.markly;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.markly.adapters.SubjectAttendanceAdapter;
import com.example.markly.data.DataProvider;
import com.example.markly.models.SubjectAttendance;

import java.util.List;

public class StudentSubjectsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_student_subjects, container, false);

        RecyclerView rvSubjects = view.findViewById(R.id.rv_subjects);
        if (rvSubjects != null) {
            com.example.markly.data.SessionManager session = new com.example.markly.data.SessionManager(requireContext());
            com.example.markly.data.DatabaseHelper db = new com.example.markly.data.DatabaseHelper(requireContext());

            java.util.List<SubjectAttendance> subjects = new java.util.ArrayList<>();
            String[] coreSubjects = db.getCoreSubjects();
            String[] colors = {"#1A73E8", "#34A853", "#FBBC05", "#EA4335", "#1A73E8", "#9C27B0"};

            for (int i = 0; i < coreSubjects.length; i++) {
                int present = db.getStudentSubjectAttendanceCount(session.getEmail(), coreSubjects[i], true);
                int absent = db.getStudentSubjectAttendanceCount(session.getEmail(), coreSubjects[i], false);
                int total = present + absent;
                
                // Construct SubjectAttendance
                subjects.add(new SubjectAttendance(coreSubjects[i], total == 0 ? 1 : total, present, colors[i % colors.length]));
            }
            
            SubjectAttendanceAdapter adapter = new SubjectAttendanceAdapter(subjects);
            rvSubjects.setLayoutManager(new LinearLayoutManager(getContext()));
            rvSubjects.setAdapter(adapter);
        }

        return view;
    }
}