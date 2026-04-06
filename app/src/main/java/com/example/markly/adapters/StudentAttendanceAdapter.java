package com.example.markly.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.markly.R;
import com.example.markly.models.Student;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentAttendanceAdapter extends RecyclerView.Adapter<StudentAttendanceAdapter.ViewHolder> {

    public static final int STATE_UNMARKED = 0;
    public static final int STATE_PRESENT = 1;
    public static final int STATE_ABSENT = 2;

    private final List<Student> students;
    private final Map<Integer, Integer> attendanceState; // position -> state
    private OnAttendanceChangedListener listener;

    public interface OnAttendanceChangedListener {
        void onAttendanceChanged(int presentCount, int absentCount, int unmarkedCount);
    }

    public StudentAttendanceAdapter(List<Student> students) {
        this.students = students;
        this.attendanceState = new HashMap<>();
        for (int i = 0; i < students.size(); i++) {
            attendanceState.put(i, STATE_UNMARKED);
        }
    }

    public void setOnAttendanceChangedListener(OnAttendanceChangedListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_student_attendance, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Student student = students.get(position);

        holder.tvName.setText(student.getName());
        holder.tvRollNo.setText("Roll No: " + student.getRollNumber());
        holder.tvInitials.setText(student.getInitials());

        int state = attendanceState.getOrDefault(position, STATE_UNMARKED);
        updateButtonStyles(holder, state);

        holder.btnPresent.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;
            int currentState = attendanceState.getOrDefault(pos, STATE_UNMARKED);
            if (currentState == STATE_PRESENT) {
                attendanceState.put(pos, STATE_UNMARKED);
            } else {
                attendanceState.put(pos, STATE_PRESENT);
            }
            notifyItemChanged(pos);
            notifyAttendanceChanged();
        });

        holder.btnAbsent.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;
            int currentState = attendanceState.getOrDefault(pos, STATE_UNMARKED);
            if (currentState == STATE_ABSENT) {
                attendanceState.put(pos, STATE_UNMARKED);
            } else {
                attendanceState.put(pos, STATE_ABSENT);
            }
            notifyItemChanged(pos);
            notifyAttendanceChanged();
        });
    }

    private void updateButtonStyles(ViewHolder holder, int state) {
        // Reset both buttons
        holder.btnPresent.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.WHITE));
        holder.btnPresent.setIconTint(android.content.res.ColorStateList.valueOf(Color.parseColor("#5F6368")));
        holder.btnPresent.setStrokeColor(android.content.res.ColorStateList.valueOf(Color.parseColor("#DADCE0")));

        holder.btnAbsent.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.WHITE));
        holder.btnAbsent.setIconTint(android.content.res.ColorStateList.valueOf(Color.parseColor("#5F6368")));
        holder.btnAbsent.setStrokeColor(android.content.res.ColorStateList.valueOf(Color.parseColor("#DADCE0")));

        // Reset card background
        holder.card.setCardBackgroundColor(Color.WHITE);

        if (state == STATE_PRESENT) {
            holder.btnPresent.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#34A853")));
            holder.btnPresent.setIconTint(android.content.res.ColorStateList.valueOf(Color.WHITE));
            holder.btnPresent.setStrokeColor(android.content.res.ColorStateList.valueOf(Color.parseColor("#34A853")));
            holder.card.setCardBackgroundColor(Color.parseColor("#F6FFF8"));
        } else if (state == STATE_ABSENT) {
            holder.btnAbsent.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#EA4335")));
            holder.btnAbsent.setIconTint(android.content.res.ColorStateList.valueOf(Color.WHITE));
            holder.btnAbsent.setStrokeColor(android.content.res.ColorStateList.valueOf(Color.parseColor("#EA4335")));
            holder.card.setCardBackgroundColor(Color.parseColor("#FFF6F5"));
        }
    }

    @Override
    public int getItemCount() {
        return students.size();
    }

    public void markAllPresent() {
        for (int i = 0; i < students.size(); i++) {
            attendanceState.put(i, STATE_PRESENT);
        }
        notifyDataSetChanged();
        notifyAttendanceChanged();
    }

    public int getPresentCount() {
        int count = 0;
        for (int state : attendanceState.values()) {
            if (state == STATE_PRESENT) count++;
        }
        return count;
    }

    public int getAbsentCount() {
        int count = 0;
        for (int state : attendanceState.values()) {
            if (state == STATE_ABSENT) count++;
        }
        return count;
    }

    public int getUnmarkedCount() {
        return students.size() - getPresentCount() - getAbsentCount();
    }

    public Map<Integer, Integer> getAttendanceState() {
        return attendanceState;
    }

    private void notifyAttendanceChanged() {
        if (listener != null) {
            listener.onAttendanceChanged(getPresentCount(), getAbsentCount(), getUnmarkedCount());
        }
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvRollNo, tvInitials;
        MaterialButton btnPresent, btnAbsent;
        MaterialCardView card;

        ViewHolder(@NonNull View v) {
            super(v);
            tvName = v.findViewById(R.id.tv_student_name);
            tvRollNo = v.findViewById(R.id.tv_roll_number);
            tvInitials = v.findViewById(R.id.tv_initials);
            btnPresent = v.findViewById(R.id.btn_present);
            btnAbsent = v.findViewById(R.id.btn_absent);
            card = (MaterialCardView) v;
        }
    }
}
