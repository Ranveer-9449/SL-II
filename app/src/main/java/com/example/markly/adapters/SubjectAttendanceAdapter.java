package com.example.markly.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.markly.R;
import com.example.markly.models.SubjectAttendance;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.util.List;

public class SubjectAttendanceAdapter extends RecyclerView.Adapter<SubjectAttendanceAdapter.ViewHolder> {

    private final List<SubjectAttendance> subjects;

    public SubjectAttendanceAdapter(List<SubjectAttendance> subjects) {
        this.subjects = subjects;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_subject_attendance, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SubjectAttendance subject = subjects.get(position);

        holder.tvSubjectName.setText(subject.getSubjectName());
        holder.tvPercentage.setText(subject.getPercentage() + "%");
        holder.tvPercentage.setTextColor(Color.parseColor(subject.getColorHex()));
        holder.progressBar.setProgress(subject.getPercentage());
        holder.progressBar.setIndicatorColor(Color.parseColor(subject.getColorHex()));

        holder.tvTotal.setText(String.valueOf(subject.getTotalClasses()));
        holder.tvPresent.setText(String.valueOf(subject.getAttendedClasses()));
        holder.tvAbsent.setText(String.valueOf(subject.getAbsentClasses()));

        // Set status badge
        String statusLabel = subject.getStatusLabel();
        holder.tvStatusBadge.setText(statusLabel);

        switch (statusLabel) {
            case "Excellent":
                holder.statusCard.setCardBackgroundColor(Color.parseColor("#E6F4EA"));
                holder.tvStatusBadge.setTextColor(Color.parseColor("#137333"));
                break;
            case "Good":
                holder.statusCard.setCardBackgroundColor(Color.parseColor("#E6F4EA"));
                holder.tvStatusBadge.setTextColor(Color.parseColor("#137333"));
                break;
            case "Average":
                holder.statusCard.setCardBackgroundColor(Color.parseColor("#FEF7E0"));
                holder.tvStatusBadge.setTextColor(Color.parseColor("#B06000"));
                break;
            case "Warning":
                holder.statusCard.setCardBackgroundColor(Color.parseColor("#FCE8E6"));
                holder.tvStatusBadge.setTextColor(Color.parseColor("#C5221F"));
                break;
        }

        // Set subject dot color
        try {
            holder.subjectDot.getBackground().setTint(Color.parseColor(subject.getColorHex()));
        } catch (Exception ignored) {}
    }

    @Override
    public int getItemCount() {
        return subjects.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvSubjectName, tvPercentage, tvTotal, tvPresent, tvAbsent, tvStatusBadge;
        LinearProgressIndicator progressBar;
        MaterialCardView statusCard;
        View subjectDot;

        ViewHolder(@NonNull View v) {
            super(v);
            tvSubjectName = v.findViewById(R.id.tv_subject_name);
            tvPercentage = v.findViewById(R.id.tv_attendance_percentage);
            progressBar = v.findViewById(R.id.progress_attendance);
            subjectDot = v.findViewById(R.id.subject_dot);

            // Find status badge and card
            statusCard = v.findViewById(R.id.status_badge_card);
            tvStatusBadge = v.findViewById(R.id.tv_status_badge);

            // Find total/present/absent
            tvTotal = v.findViewById(R.id.tv_total_count);
            tvPresent = v.findViewById(R.id.tv_present_count);
            tvAbsent = v.findViewById(R.id.tv_absent_count);
        }
    }
}
