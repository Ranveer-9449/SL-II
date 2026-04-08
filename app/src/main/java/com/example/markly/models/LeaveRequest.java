package com.example.markly.models;

public class LeaveRequest {
    private String studentName;
    private String date;
    private String leaveType;
    private String reason;
    private String status;

    public LeaveRequest(String studentName, String date, String leaveType, String reason) {
        this.studentName = studentName;
        this.date = date;
        this.leaveType = leaveType;
        this.reason = reason;
        this.status = "Pending";
    }

    public String getStudentName() { return studentName; }

    public String getDate() { return date; }
    public String getLeaveType() { return leaveType; }
    public String getReason() { return reason; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
