package com.example.markly.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "markly.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_USERS = "users";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_IS_TEACHER = "is_teacher";
    
    // Constant Admin Account Details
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
                + COLUMN_IS_TEACHER + " INTEGER" + ")";
        db.execSQL(CREATE_USERS_TABLE);
        
        // Insert default admin
        insertAdmin(db);
    }

    private void insertAdmin(SQLiteDatabase db) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_EMAIL, ADMIN_EMAIL);
        values.put(COLUMN_PASSWORD, ADMIN_PASS);
        values.put(COLUMN_IS_TEACHER, 1);
        db.insert(TABLE_USERS, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    /**
     * Authenticates user. If email is admin, checks password. 
     * If user doesn't exist, auto registers as student.
     * Returns true if successful (either logged in or registered).
     * Populates output 'isTeacherOut' flag array.
     */
    public boolean loginOrCreateUser(String email, String password, boolean[] isTeacherOut) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COLUMN_EMAIL, COLUMN_PASSWORD, COLUMN_IS_TEACHER},
                COLUMN_EMAIL + "=?",
                new String[]{email}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            // User exists
            String dbPassword = cursor.getString(1);
            int isTeacherInt = cursor.getInt(2);
            cursor.close();
            
            if (dbPassword.equals(password)) {
                isTeacherOut[0] = (isTeacherInt == 1);
                return true;
            } else {
                return false; // Wrong password
            }
        }

        if (cursor != null) {
            cursor.close();
        }

        // If email doesn't exist, create student
        SQLiteDatabase writeDb = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_PASSWORD, password);
        values.put(COLUMN_IS_TEACHER, 0); // They are a student

        long id = writeDb.insert(TABLE_USERS, null, values);
        if (id != -1) {
            isTeacherOut[0] = false;
            return true;
        }

        return false;
    }
}
