package com.example.markly.models;

public class ClassInfo {
    private String subjectName;
    private String year;
    private String branch;
    private String section;
    private int studentCount;
    private String iconColorHex;

    public ClassInfo(String subjectName, String year, String branch, String section, int studentCount, String iconColorHex) {
        this.subjectName = subjectName;
        this.year = year;
        this.branch = branch;
        this.section = section;
        this.studentCount = studentCount;
        this.iconColorHex = iconColorHex;
    }

    public String getSubjectName() { return subjectName; }
    public String getYear() { return year; }
    public String getBranch() { return branch; }
    public String getSection() { return section; }
    public int getStudentCount() { return studentCount; }
    public String getIconColorHex() { return iconColorHex; }

    public String getDisplayInfo() {
        return year + " " + branch + " - Section " + section;
    }
}
