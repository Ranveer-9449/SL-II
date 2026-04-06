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
            List<SubjectAttendance> subjects = DataProvider.getSubjectAttendances();
            SubjectAttendanceAdapter adapter = new SubjectAttendanceAdapter(subjects);
            rvSubjects.setLayoutManager(new LinearLayoutManager(getContext()));
            rvSubjects.setAdapter(adapter);
        }

        return view;
    }
}