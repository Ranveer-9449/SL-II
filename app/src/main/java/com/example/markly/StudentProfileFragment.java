package com.example.markly;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.markly.data.SessionManager;

public class StudentProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_student_profile, container, false);

        SessionManager sessionManager = new SessionManager(requireContext());

        TextView tvName = view.findViewById(R.id.profile_name);
        TextView tvEmail = view.findViewById(R.id.tv_profile_email);
        TextView tvRoll = view.findViewById(R.id.tv_profile_roll);
        TextView tvInitials = view.findViewById(R.id.tv_profile_initials);

        if (tvName != null) tvName.setText(sessionManager.getName());
        if (tvEmail != null) tvEmail.setText(sessionManager.getEmail());
        if (tvRoll != null) tvRoll.setText(sessionManager.getRollNumber());
        
        if (tvInitials != null) {
            String name = sessionManager.getName();
            if (name != null && !name.isEmpty()) {
                String initials = String.valueOf(name.charAt(0)).toUpperCase();
                int spaceIdx = name.indexOf(' ');
                if (spaceIdx != -1 && spaceIdx + 1 < name.length()) {
                    initials += name.charAt(spaceIdx + 1);
                }
                tvInitials.setText(initials.toUpperCase());
            }
        }

        View btnLogout = view.findViewById(R.id.btn_logout);
        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> {
                sessionManager.logoutUser();
                Intent intent = new Intent(getActivity(), LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            });
        }

        return view;
    }
}