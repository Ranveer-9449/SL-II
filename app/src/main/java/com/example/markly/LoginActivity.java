package com.example.markly;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;

public class LoginActivity extends AppCompatActivity {

    private MaterialButtonToggleGroup roleToggleGroup;
    private MaterialButton btnSignIn;
    private boolean isTeacher = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        roleToggleGroup = findViewById(R.id.role_toggle_group);
        btnSignIn = findViewById(R.id.btn_sign_in);

        roleToggleGroup.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                isTeacher = checkedId == R.id.btn_teacher_role;
            }
        });

        // Default selection
        roleToggleGroup.check(R.id.btn_student_role);

        btnSignIn.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            intent.putExtra("IS_TEACHER", isTeacher);
            startActivity(intent);
            finish();
        });
    }
}