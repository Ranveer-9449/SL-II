package com.example.markly;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.markly.adapters.ClassListAdapter;
import com.example.markly.data.DataProvider;
import com.example.markly.models.ClassInfo;

import java.util.List;

public class TeacherHomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_teacher_home, container, false);

        RecyclerView rvClasses = view.findViewById(R.id.rv_classes);
        if (rvClasses != null) {
            List<ClassInfo> classes = DataProvider.getTeacherClasses();
            ClassListAdapter adapter = new ClassListAdapter(classes);
            adapter.setOnClassClickListener(classInfo -> {
                Intent intent = new Intent(getActivity(), AttendanceManagementActivity.class);
                intent.putExtra("SUBJECT_NAME", classInfo.getSubjectName());
                intent.putExtra("CLASS_INFO", classInfo.getDisplayInfo());
                intent.putExtra("STUDENT_COUNT", classInfo.getStudentCount());
                startActivity(intent);
            });
            rvClasses.setLayoutManager(new LinearLayoutManager(getContext()));
            rvClasses.setAdapter(adapter);
        }

        return view;
    }
}