package com.example.markly.data;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private static final String PREF_NAME = "MarklySession";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_IS_TEACHER = "isTeacher";
    private static final String KEY_NAME = "name";
    private static final String KEY_ROLL = "roll_number";

    private SharedPreferences pref;
    private SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public void createLoginSession(String email, boolean isTeacher, String name, String roll) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putString(KEY_EMAIL, email);
        editor.putBoolean(KEY_IS_TEACHER, isTeacher);
        editor.putString(KEY_NAME, name);
        editor.putString(KEY_ROLL, roll);
        editor.apply();
    }

    public boolean isLoggedIn() {
        return pref.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public boolean isTeacher() {
        return pref.getBoolean(KEY_IS_TEACHER, false);
    }

    public String getEmail() {
        return pref.getString(KEY_EMAIL, "");
    }
    
    public String getName() {
        return pref.getString(KEY_NAME, "");
    }

    public String getRollNumber() {
        return pref.getString(KEY_ROLL, "");
    }

    public void logoutUser() {
        editor.clear();
        editor.apply();
    }
}
