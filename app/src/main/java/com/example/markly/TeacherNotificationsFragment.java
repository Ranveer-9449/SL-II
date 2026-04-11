package com.example.markly;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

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

    private RecyclerView rvLeaves;
    private View emptyView;
    private LeaveRequestAdapter adapter;
    private List<LeaveRequest> requests;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_teacher_notifications, container, false);

        rvLeaves = view.findViewById(R.id.rv_leaves);
        emptyView = view.findViewById(R.id.tv_empty);
        requests = new ArrayList<>();
        
        loadLeaves();

        return view;
    }

    private void loadLeaves() {
        DatabaseHelper db = new DatabaseHelper(requireContext());
        Cursor cursor = db.getAllLeaveRequests();
        requests.clear();
        
        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                String date = cursor.getString(2);
                String reason = cursor.getString(3);
                String type = cursor.getString(4);
                String status = cursor.getString(5);
                requests.add(new LeaveRequest(id, name, date, type, reason, status));
            } while (cursor.moveToNext());
            cursor.close();
        }

        if (requests.isEmpty()) {
            rvLeaves.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
        } else {
            emptyView.setVisibility(View.GONE);
            rvLeaves.setVisibility(View.VISIBLE);
            
            if (adapter == null) {
                adapter = new LeaveRequestAdapter(requests, true);
                adapter.setOnLeaveActionListener(new LeaveRequestAdapter.OnLeaveActionListener() {
                    @Override
                    public void onAccept(LeaveRequest request) {
                        if (db.updateLeaveStatus(request.getId(), "Approved")) {
                            Toast.makeText(getContext(), "Approved", Toast.LENGTH_SHORT).show();
                            loadLeaves();
                        }
                    }

                    @Override
                    public void onReject(LeaveRequest request) {
                        if (db.updateLeaveStatus(request.getId(), "Rejected")) {
                            Toast.makeText(getContext(), "Rejected", Toast.LENGTH_SHORT).show();
                            loadLeaves();
                        }
                    }
                });
                rvLeaves.setLayoutManager(new LinearLayoutManager(getContext()));
                rvLeaves.setAdapter(adapter);
            } else {
                adapter.notifyDataSetChanged();
            }
        }
    }
}
