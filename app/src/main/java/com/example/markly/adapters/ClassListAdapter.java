package com.example.markly.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.markly.R;
import com.example.markly.models.ClassInfo;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class ClassListAdapter extends RecyclerView.Adapter<ClassListAdapter.ViewHolder> {

    private final List<ClassInfo> classes;
    private OnClassClickListener listener;

    public interface OnClassClickListener {
        void onClassClick(ClassInfo classInfo);
    }

    public ClassListAdapter(List<ClassInfo> classes) {
        this.classes = classes;
    }

    public void setOnClassClickListener(OnClassClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_class_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ClassInfo classInfo = classes.get(position);

        holder.tvSubjectName.setText(classInfo.getSubjectName());
        holder.tvClassInfo.setText(classInfo.getDisplayInfo());
        holder.tvStudentCount.setText(classInfo.getStudentCount() + " students");

        try {
            holder.iconCard.setCardBackgroundColor(Color.parseColor(classInfo.getIconColorHex()));
        } catch (Exception ignored) {}

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onClassClick(classInfo);
            }
        });
    }

    @Override
    public int getItemCount() {
        return classes.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvSubjectName, tvClassInfo, tvStudentCount;
        MaterialCardView iconCard;

        ViewHolder(@NonNull View v) {
            super(v);
            tvSubjectName = v.findViewById(R.id.tv_class_subject);
            tvClassInfo = v.findViewById(R.id.tv_class_info);
            tvStudentCount = v.findViewById(R.id.tv_student_count);
            iconCard = v.findViewById(R.id.icon_card);
        }
    }
}
