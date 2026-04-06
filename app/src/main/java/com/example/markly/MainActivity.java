package com.example.markly;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private boolean isTeacher = false;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        isTeacher = getIntent().getBooleanExtra("IS_TEACHER", false);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        if (isTeacher) {
            bottomNavigationView.getMenu().clear();
            bottomNavigationView.inflateMenu(R.menu.teacher_nav_menu);
            loadFragment(new TeacherHomeFragment());
        } else {
            loadFragment(new StudentHomeFragment());
        }

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            Fragment fragment = null;

            if (id == R.id.nav_home || id == R.id.nav_teacher_home) {
                fragment = isTeacher ? new TeacherHomeFragment() : new StudentHomeFragment();
            } else if (id == R.id.nav_subjects) {
                fragment = new StudentSubjectsFragment();
            } else if (id == R.id.nav_holidays) {
                fragment = new StudentCalendarFragment();
            } else if (id == R.id.nav_profile) {
                fragment = new StudentProfileFragment();
            } else if (id == R.id.nav_teacher_profile) {
                fragment = new TeacherProfileFragment();
            } else if (id == R.id.nav_reports) {
                fragment = new StudentSubjectsFragment(); // Reports shows subject stats
            }

            if (fragment != null) {
                // Clear back stack when switching tabs
                if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
                    getSupportFragmentManager().popBackStackImmediate(null,
                            androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE);
                }
                loadFragment(fragment);
                return true;
            }
            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    /**
     * Opens the Leave Request screen as a fragment with back stack support.
     * Called from StudentHomeFragment Quick Actions.
     */
    public void openLeaveRequest() {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new LeaveRequestFragment())
                .addToBackStack("leave_request")
                .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN)
                .commit();
    }

    @Override
    public void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            getSupportFragmentManager().popBackStack();
        } else {
            super.onBackPressed();
        }
    }
}