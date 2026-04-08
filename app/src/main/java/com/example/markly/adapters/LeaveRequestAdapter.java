package com.example.markly.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.markly.R;
import com.example.markly.models.LeaveRequest;

import java.util.List;

public class LeaveRequestAdapter extends RecyclerView.Adapter<LeaveRequestAdapter.ViewHolder> {

    private final List<LeaveRequest> requestList;

    public LeaveRequestAdapter(List<LeaveRequest> requestList) {
        this.requestList = requestList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_leave_request, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LeaveRequest request = requestList.get(position);
        holder.tvName.setText(request.getStudentName());
        holder.tvDate.setText("Date: " + request.getDate());
        holder.tvType.setText(request.getLeaveType());
        holder.tvReason.setText(request.getReason());
    }

    @Override
    public int getItemCount() {
        return requestList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDate, tvType, tvReason;

        ViewHolder(View view) {
            super(view);
            tvName = view.findViewById(R.id.tv_leave_name);
            tvDate = view.findViewById(R.id.tv_leave_date);
            tvType = view.findViewById(R.id.tv_leave_type);
            tvReason = view.findViewById(R.id.tv_leave_reason);
        }
    }
}
