package com.example.markly.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.markly.R;
import com.example.markly.models.LeaveRequest;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class LeaveRequestAdapter extends RecyclerView.Adapter<LeaveRequestAdapter.ViewHolder> {

    private final List<LeaveRequest> requestList;
    private final boolean isTeacher;
    private OnLeaveActionListener listener;

    public interface OnLeaveActionListener {
        void onAccept(LeaveRequest request);
        void onReject(LeaveRequest request);
    }

    public LeaveRequestAdapter(List<LeaveRequest> requestList, boolean isTeacher) {
        this.requestList = requestList;
        this.isTeacher = isTeacher;
    }

    public void setOnLeaveActionListener(OnLeaveActionListener listener) {
        this.listener = listener;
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
        
        holder.tvStatus.setVisibility(View.VISIBLE);
        holder.tvStatus.setText("Status: " + request.getStatus());
        if ("Approved".equals(request.getStatus())) {
            holder.tvStatus.setTextColor(Color.parseColor("#34A853"));
            holder.llActionButtons.setVisibility(View.GONE);
        } else if ("Rejected".equals(request.getStatus())) {
            holder.tvStatus.setTextColor(Color.parseColor("#EA4335"));
            holder.llActionButtons.setVisibility(View.GONE);
        } else {
            holder.tvStatus.setTextColor(Color.parseColor("#FF9800"));
            if (isTeacher) {
                holder.llActionButtons.setVisibility(View.VISIBLE);
            } else {
                holder.llActionButtons.setVisibility(View.GONE);
            }
        }

        holder.btnAccept.setOnClickListener(v -> {
            if (listener != null) listener.onAccept(request);
        });

        holder.btnReject.setOnClickListener(v -> {
            if (listener != null) listener.onReject(request);
        });
    }

    @Override
    public int getItemCount() {
        return requestList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDate, tvType, tvReason, tvStatus;
        View llActionButtons;
        MaterialButton btnAccept, btnReject;

        ViewHolder(View view) {
            super(view);
            tvName = view.findViewById(R.id.tv_leave_name);
            tvDate = view.findViewById(R.id.tv_leave_date);
            tvType = view.findViewById(R.id.tv_leave_type);
            tvReason = view.findViewById(R.id.tv_leave_reason);
            tvStatus = view.findViewById(R.id.tv_leave_status);
            llActionButtons = view.findViewById(R.id.ll_action_buttons);
            btnAccept = view.findViewById(R.id.btn_accept);
            btnReject = view.findViewById(R.id.btn_reject);
        }
    }
}
