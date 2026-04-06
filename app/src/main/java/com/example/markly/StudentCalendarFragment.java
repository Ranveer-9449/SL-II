package com.example.markly;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CalendarView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class StudentCalendarFragment extends Fragment {

    private final Set<String> holidays = new HashSet<>();
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_student_calendar, container, false);

        // Define some holidays
        holidays.add("26-01-2026");  // Republic Day
        holidays.add("14-03-2026");  // Holi
        holidays.add("03-04-2026");  // Good Friday
        holidays.add("14-04-2026");  // Ambedkar Jayanti
        holidays.add("15-08-2026");  // Independence Day
        holidays.add("02-10-2026");  // Gandhi Jayanti

        CalendarView calendarView = view.findViewById(R.id.calendar_view);
        if (calendarView != null) {
            calendarView.setOnDateChangeListener((cv, year, month, dayOfMonth) -> {
                Calendar cal = Calendar.getInstance();
                cal.set(year, month, dayOfMonth);
                String dateStr = dateFormat.format(cal.getTime());

                String message;
                if (holidays.contains(dateStr)) {
                    message = dateStr + "\n\n🔴 Holiday";
                } else {
                    int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
                    if (dayOfWeek == Calendar.SUNDAY) {
                        message = dateStr + "\n\n⚪ Sunday - No Classes";
                    } else {
                        message = dateStr + "\n\n🟢 Working Day";
                    }
                }

                new AlertDialog.Builder(requireContext())
                    .setTitle("Date Details")
                    .setMessage(message)
                    .setPositiveButton("OK", null)
                    .show();
            });
        }

        return view;
    }
}