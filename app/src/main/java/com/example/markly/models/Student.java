package com.example.markly.models;

public class Student {
    private String name;
    private String rollNumber;
    private String email;
    private String phone;
    private String initials;

    public Student(String name, String rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.email = "";
        this.phone = "";
        this.initials = generateInitials(name);
    }

    public Student(String name, String rollNumber, String email, String phone) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.email = email;
        this.phone = phone;
        this.initials = generateInitials(name);
    }

    private String generateInitials(String name) {
        if (name == null || name.isEmpty()) return "??";
        String[] parts = name.trim().split("\\s+");
        if (parts.length >= 2) {
            return ("" + parts[0].charAt(0) + parts[1].charAt(0)).toUpperCase();
        }
        return ("" + parts[0].charAt(0)).toUpperCase();
    }

    public String getName() { return name; }
    public String getRollNumber() { return rollNumber; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getInitials() { return initials; }
}
