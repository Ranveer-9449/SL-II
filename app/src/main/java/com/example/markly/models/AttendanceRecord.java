package com.example.markly.models;

public class AttendanceRecord {
    private String date;
    private String studentName;
    private String rollNumber;
    private boolean isPresent;

    public AttendanceRecord(String date, String studentName, String rollNumber, boolean isPresent) {
        this.date = date;
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.isPresent = isPresent;
    }

    public String getDate() { return date; }
    public String getStudentName() { return studentName; }
    public String getRollNumber() { return rollNumber; }
    public boolean isPresent() { return isPresent; }
    public void setPresent(boolean present) { isPresent = present; }
}
