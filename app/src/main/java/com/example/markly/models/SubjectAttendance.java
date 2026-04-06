package com.example.markly.models;

public class SubjectAttendance {
    private String subjectName;
    private int totalClasses;
    private int attendedClasses;
    private String colorHex;

    public SubjectAttendance(String subjectName, int totalClasses, int attendedClasses, String colorHex) {
        this.subjectName = subjectName;
        this.totalClasses = totalClasses;
        this.attendedClasses = attendedClasses;
        this.colorHex = colorHex;
    }

    public String getSubjectName() { return subjectName; }
    public int getTotalClasses() { return totalClasses; }
    public int getAttendedClasses() { return attendedClasses; }
    public int getAbsentClasses() { return totalClasses - attendedClasses; }
    public String getColorHex() { return colorHex; }

    public int getPercentage() {
        if (totalClasses == 0) return 0;
        return (int) Math.round((attendedClasses * 100.0) / totalClasses);
    }

    public String getStatusLabel() {
        int pct = getPercentage();
        if (pct >= 90) return "Excellent";
        if (pct >= 80) return "Good";
        if (pct >= 75) return "Average";
        return "Warning";
    }
}
