package com.example.markly.data;

import com.example.markly.models.ClassInfo;
import com.example.markly.models.Student;
import com.example.markly.models.SubjectAttendance;

import java.util.ArrayList;
import java.util.List;

public class DataProvider {

    public static List<Student> getStudentsForClass(String className) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Aarav Sharma", "CS001", "aarav@college.edu", "+91 98765 43201"));
        students.add(new Student("Bhavya Patel", "CS002", "bhavya@college.edu", "+91 98765 43202"));
        students.add(new Student("Chirag Mehta", "CS003", "chirag@college.edu", "+91 98765 43203"));
        students.add(new Student("Diya Gupta", "CS004", "diya@college.edu", "+91 98765 43204"));
        students.add(new Student("Eshan Kumar", "CS005", "eshan@college.edu", "+91 98765 43205"));
        students.add(new Student("Falguni Joshi", "CS006", "falguni@college.edu", "+91 98765 43206"));
        students.add(new Student("Gaurav Singh", "CS007", "gaurav@college.edu", "+91 98765 43207"));
        students.add(new Student("Harsh Verma", "CS008", "harsh@college.edu", "+91 98765 43208"));
        students.add(new Student("Ishita Reddy", "CS009", "ishita@college.edu", "+91 98765 43209"));
        students.add(new Student("Jay Desai", "CS010", "jay@college.edu", "+91 98765 43210"));
        return students;
    }

    public static List<ClassInfo> getTeacherClasses() {
        List<ClassInfo> classes = new ArrayList<>();
        classes.add(new ClassInfo("Data Structures", "SY", "CSE", "A", 45, "#E8F0FE"));
        classes.add(new ClassInfo("DBMS", "TY", "IT", "B", 42, "#E6F4EA"));
        classes.add(new ClassInfo("Operating Systems", "SY", "CSE", "B", 38, "#FEF7E0"));
        classes.add(new ClassInfo("Computer Networks", "TY", "CSE", "A", 40, "#FCE8E6"));
        classes.add(new ClassInfo("Web Technologies", "FY", "IT", "A", 50, "#F3E8FD"));
        return classes;
    }

    public static List<SubjectAttendance> getSubjectAttendances() {
        List<SubjectAttendance> subjects = new ArrayList<>();
        subjects.add(new SubjectAttendance("Data Structures", 40, 36, "#1A73E8"));
        subjects.add(new SubjectAttendance("DBMS", 40, 34, "#34A853"));
        subjects.add(new SubjectAttendance("Operating Systems", 40, 37, "#FBBC05"));
        subjects.add(new SubjectAttendance("Computer Networks", 40, 33, "#EA4335"));
        subjects.add(new SubjectAttendance("Web Technologies", 40, 35, "#1A73E8"));
        subjects.add(new SubjectAttendance("Software Engineering", 13, 11, "#9C27B0"));
        return subjects;
    }

    public static int getTotalPresent() {
        int total = 0;
        for (SubjectAttendance s : getSubjectAttendances()) {
            total += s.getAttendedClasses();
        }
        return total;
    }

    public static int getTotalClasses() {
        int total = 0;
        for (SubjectAttendance s : getSubjectAttendances()) {
            total += s.getTotalClasses();
        }
        return total;
    }

    public static int getTotalAbsent() {
        return getTotalClasses() - getTotalPresent();
    }

    public static double getOverallPercentage() {
        int totalClasses = getTotalClasses();
        if (totalClasses == 0) return 0;
        return Math.round((getTotalPresent() * 1000.0) / totalClasses) / 10.0;
    }

    public static String[] getLeaveTypes() {
        return new String[]{"Sick Leave", "Personal Leave", "Family Emergency", "Medical Appointment", "Other"};
    }

    public static String[] getHolidayNames() {
        return new String[]{
            "Republic Day", "Holi", "Good Friday", "Eid ul-Fitr",
            "Independence Day", "Gandhi Jayanti", "Diwali", "Christmas"
        };
    }
}
