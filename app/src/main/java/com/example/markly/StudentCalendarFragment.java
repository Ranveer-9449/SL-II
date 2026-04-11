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

        // Define 12 Major Indian Holidays (2026 Dates)
        holidays.add("26-01-2026");  // Republic Day
        holidays.add("15-02-2026");  // Maha Shivaratri
        holidays.add("03-03-2026");  // Holi
        holidays.add("20-03-2026");  // Eid ul-Fitr
        holidays.add("28-03-2026");  // Ram Navami
        holidays.add("14-04-2026");  // Ambedkar Jayanti
        holidays.add("15-08-2026");  // Independence Day
        holidays.add("28-08-2026");  // Raksha Bandhan
        holidays.add("04-09-2026");  // Janmashtami
        holidays.add("02-10-2026");  // Gandhi Jayanti
        holidays.add("18-10-2026");  // Dussehra
        holidays.add("08-11-2026");  // Diwali
        holidays.add("25-12-2026");  // Christmas (adding it just in case, typical for colleges)

        com.applandeo.materialcalendarview.CalendarView calendarView = view.findViewById(R.id.calendar_view);
        if (calendarView != null) {
            java.util.List<com.applandeo.materialcalendarview.EventDay> events = new java.util.ArrayList<>();
            for (String splitHoliday : holidays) {
                try {
                    java.util.Date d = dateFormat.parse(splitHoliday);
                    if (d != null) {
                        Calendar c = Calendar.getInstance();
                        c.setTime(d);
                        events.add(new com.applandeo.materialcalendarview.EventDay(c, R.drawable.dot_red));
                    }
                } catch (Exception e) {}
            }
            calendarView.setEvents(events);

            calendarView.setOnDayClickListener(new com.applandeo.materialcalendarview.listeners.OnDayClickListener() {
                @Override
                public void onDayClick(com.applandeo.materialcalendarview.EventDay eventDay) {
                    Calendar cal = eventDay.getCalendar();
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
                }
            });
        }

        return view;
    }
}