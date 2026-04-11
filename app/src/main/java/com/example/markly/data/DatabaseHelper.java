package com.example.markly.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.markly.models.Student;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "markly.db";
    private static final int DATABASE_VERSION = 3;

    // USERS TABLE
    private static final String TABLE_USERS = "users";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_IS_TEACHER = "is_teacher";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_ROLL = "roll_number";

    // ATTENDANCE TABLE
    private static final String TABLE_ATTENDANCE = "attendance";
    private static final String COLUMN_ATT_ID = "id";
    private static final String COLUMN_ATT_EMAIL = "student_email";
    private static final String COLUMN_ATT_SUBJECT = "subject";
    private static final String COLUMN_ATT_DATE = "date";
    private static final String COLUMN_ATT_STATUS = "is_present"; // 1=Present, 0=Absent

    // LEAVE REQUESTS TABLE
    private static final String TABLE_LEAVES = "leave_requests";
    private static final String COLUMN_LV_ID = "id";
    private static final String COLUMN_LV_EMAIL = "student_email";
    private static final String COLUMN_LV_DATE = "date";
    private static final String COLUMN_LV_REASON = "reason";
    private static final String COLUMN_LV_TYPE = "leave_type";
    private static final String COLUMN_LV_STATUS = "status"; // e.g. "Pending"

    public static final String ADMIN_EMAIL = "admin@markly.com";
    public static final String ADMIN_PASS = "admin123";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_EMAIL + " TEXT UNIQUE,"
                + COLUMN_PASSWORD + " TEXT,"
                + COLUMN_NAME + " TEXT,"
                + COLUMN_ROLL + " TEXT,"
                + COLUMN_IS_TEACHER + " INTEGER" + ")";

        String CREATE_ATTENDANCE_TABLE = "CREATE TABLE " + TABLE_ATTENDANCE + "("
                + COLUMN_ATT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_ATT_EMAIL + " TEXT,"
                + COLUMN_ATT_SUBJECT + " TEXT,"
                + COLUMN_ATT_DATE + " TEXT,"
                + COLUMN_ATT_STATUS + " INTEGER,"
                + "UNIQUE(" + COLUMN_ATT_EMAIL + ", " + COLUMN_ATT_SUBJECT + ", " + COLUMN_ATT_DATE + ")" + ")";

        String CREATE_LEAVES_TABLE = "CREATE TABLE " + TABLE_LEAVES + "("
                + COLUMN_LV_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_LV_EMAIL + " TEXT,"
                + COLUMN_LV_DATE + " TEXT,"
                + COLUMN_LV_REASON + " TEXT,"
                + COLUMN_LV_TYPE + " TEXT,"
                + COLUMN_LV_STATUS + " TEXT" + ")";

        db.execSQL(CREATE_USERS_TABLE);
        db.execSQL(CREATE_ATTENDANCE_TABLE);
        db.execSQL(CREATE_LEAVES_TABLE);

        seedData(db);
    }

    private void seedData(SQLiteDatabase db) {
        // 1. Admin
        insertUser(db, ADMIN_EMAIL, ADMIN_PASS, "Administrator", "T001", 1);
        
        // 2. Students 
        insertUser(db, "aarav@college.edu", "student123", "Aarav Sharma", "CS001", 0);
        insertUser(db, "bhavya@college.edu", "student123", "Bhavya Patel", "CS002", 0);
        insertUser(db, "chirag@college.edu", "student123", "Chirag Mehta", "CS003", 0);
        insertUser(db, "diya@college.edu", "student123", "Diya Gupta", "CS004", 0);
        insertUser(db, "eshan@college.edu", "student123", "Eshan Kumar", "CS005", 0);
        insertUser(db, "falguni@college.edu", "student123", "Falguni Joshi", "CS006", 0);
        insertUser(db, "gaurav@college.edu", "student123", "Gaurav Singh", "CS007", 0);
        insertUser(db, "harsh@college.edu", "student123", "Harsh Verma", "CS008", 0);
        insertUser(db, "ishita@college.edu", "student123", "Ishita Reddy", "CS009", 0);
        insertUser(db, "jay@college.edu", "student123", "Jay Desai", "CS010", 0);
        insertUser(db, "kavya@college.edu", "student123", "Kavya Nair", "CS011", 0);
        insertUser(db, "lakshya@college.edu", "student123", "Lakshya Rao", "CS012", 0);
        insertUser(db, "mahi@college.edu", "student123", "Mahi Iyer", "CS013", 0);
        insertUser(db, "neel@college.edu", "student123", "Neel Das", "CS014", 0);
        insertUser(db, "om@college.edu", "student123", "Om Bhatia", "CS015", 0);
        insertUser(db, "payal@college.edu", "student123", "Payal Saini", "CS016", 0);
        insertUser(db, "rohan@college.edu", "student123", "Rohan Tyagi", "CS017", 0);
        insertUser(db, "sneha@college.edu", "student123", "Sneha Kapoor", "CS018", 0);
        insertUser(db, "tanvi@college.edu", "student123", "Tanvi Thakur", "CS019", 0);
        insertUser(db, "uday@college.edu", "student123", "Uday Choudhury", "CS020", 0);
    }

    private void insertUser(SQLiteDatabase db, String email, String pwd, String name, String roll, int isTeacher) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_PASSWORD, pwd);
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_ROLL, roll);
        values.put(COLUMN_IS_TEACHER, isTeacher);
        db.insert(TABLE_USERS, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ATTENDANCE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LEAVES);
        onCreate(db);
    }

    /**
     * Authenticates user. Returns string array [isTeacher("1"|"0"), name, rollNumber].
     * Returns null if failed.
     */
    public String[] loginUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COLUMN_PASSWORD, COLUMN_IS_TEACHER, COLUMN_NAME, COLUMN_ROLL},
                COLUMN_EMAIL + "=?",
                new String[]{email}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            String dbPassword = cursor.getString(0);
            if (dbPassword.equals(password)) {
                String[] result = new String[]{
                        String.valueOf(cursor.getInt(1)),
                        cursor.getString(2),
                        cursor.getString(3)
                };
                cursor.close();
                return result;
            }
        }
        if (cursor != null) cursor.close();
        return null;
    }

    // --- LEAVE METHODS --- //
    public boolean submitLeaveRequest(String email, String date, String reason, String type) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_LV_EMAIL, email);
        cv.put(COLUMN_LV_DATE, date);
        cv.put(COLUMN_LV_REASON, reason);
        cv.put(COLUMN_LV_TYPE, type);
        cv.put(COLUMN_LV_STATUS, "Pending");
        long res = db.insert(TABLE_LEAVES, null, cv);
        return res != -1;
    }

    public Cursor getAllLeaveRequests() {
        SQLiteDatabase db = this.getReadableDatabase();
        // JOIN with users to get the student name
        String query = "SELECT l.id, u.name, l.date, l.reason, l.leave_type, l.status FROM leave_requests l INNER JOIN users u ON l.student_email = u.email ORDER BY l.id DESC";
        return db.rawQuery(query, null);
    }

    public boolean updateLeaveStatus(int id, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_LV_STATUS, status);
        int rows = db.update(TABLE_LEAVES, cv, COLUMN_LV_ID + "=?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    public Cursor getStudentLeaveRequests(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_LEAVES, null, COLUMN_LV_EMAIL + "=?", new String[]{email}, null, null, COLUMN_LV_ID + " DESC");
    }

    // --- ATTENDANCE METHODS --- //
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COLUMN_NAME, COLUMN_ROLL, COLUMN_EMAIL},
                COLUMN_IS_TEACHER + "=0", null, null, null, COLUMN_ROLL + " ASC");
        
        if (cursor != null && cursor.moveToFirst()) {
            do {
                // Constructor expects: (name, roll, email, phone)
                // We'll pass empty for phone since we didn't add it.
                students.add(new Student(cursor.getString(0), cursor.getString(1), cursor.getString(2), ""));
            } while (cursor.moveToNext());
        }
        if (cursor != null) cursor.close();
        return students;
    }

    public void submitAttendance(String subject, String date, String email, boolean isPresent) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_ATT_EMAIL, email);
        cv.put(COLUMN_ATT_SUBJECT, subject);
        cv.put(COLUMN_ATT_DATE, date);
        cv.put(COLUMN_ATT_STATUS, isPresent ? 1 : 0);
        // Replace overrides if it already exists for that user on that specific date and subject
        db.replace(TABLE_ATTENDANCE, null, cv);
    }

    /** 
     * Get specific student attendance count for a subject 
     */
    public int getStudentSubjectAttendanceCount(String email, String subject, boolean isPresent) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_ATTENDANCE + 
            " WHERE " + COLUMN_ATT_EMAIL + "=? AND " + COLUMN_ATT_SUBJECT + "=? AND " + COLUMN_ATT_STATUS + "=?", 
            new String[]{email, subject, isPresent ? "1" : "0"});
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        if (cursor != null) cursor.close();
        return count;
    }

    /** 
     * Get Total student classes handled across all subjects overall
     */
    public int getStudentTotalClassesHeld(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_ATTENDANCE + " WHERE " + COLUMN_ATT_EMAIL + "=?", new String[]{email});
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) count = cursor.getInt(0);
        if (cursor != null) cursor.close();
        return count;
    }

    public int getStudentTotalClassesAttended(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_ATTENDANCE + " WHERE " + COLUMN_ATT_EMAIL + "=? AND " + COLUMN_ATT_STATUS + "=1", new String[]{email});
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) count = cursor.getInt(0);
        if (cursor != null) cursor.close();
        return count;
    }

    // List of subjects taught available for tracking
    public String[] getCoreSubjects() {
        return new String[]{"Data Structures", "DBMS", "Operating Systems", "Computer Networks", "Web Technologies", "Software Engineering"};
    }
}
