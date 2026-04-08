package com.example.markly;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.markly.adapters.LeaveRequestAdapter;
import com.example.markly.data.DatabaseHelper;
import com.example.markly.models.LeaveRequest;

import java.util.ArrayList;
import java.util.List;

public class TeacherNotificationsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_teacher_notifications, container, false);

        RecyclerView rvLeaves = view.findViewById(R.id.rv_leaves);
        View emptyView = view.findViewById(R.id.tv_empty);
        
        DatabaseHelper db = new DatabaseHelper(requireContext());
        Cursor cursor = db.getAllLeaveRequests();
        
        List<LeaveRequest> requests = new ArrayList<>();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                // columns: l.id, u.name, l.date, l.reason, l.leave_type, l.status
                String name = cursor.getString(1);
                String date = cursor.getString(2);
                String reason = cursor.getString(3);
                String type = cursor.getString(4);
                requests.add(new LeaveRequest(name, date, type, reason));
            } while (cursor.moveToNext());
            cursor.close();
        }

        if (requests.isEmpty()) {
            rvLeaves.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
        } else {
            emptyView.setVisibility(View.GONE);
            rvLeaves.setVisibility(View.VISIBLE);
            LeaveRequestAdapter adapter = new LeaveRequestAdapter(requests);
            rvLeaves.setLayoutManager(new LinearLayoutManager(getContext()));
            rvLeaves.setAdapter(adapter);
        }

        return view;
    }
}
