package com.example.idclab;

import android.content.Context;
import android.content.SharedPreferences;

public class Prefs {
    private static final String FILE = "idc_lab_prefs";
    private final SharedPreferences sp;
    public Prefs(Context c) { sp = c.getSharedPreferences(FILE, Context.MODE_PRIVATE); }
    public void saveUser(String name, String email, String password) {
        sp.edit().putString("name", name).putString("email", email)
                .putString("password", password).apply();
    }
    public boolean hasUser() { return !sp.getString("email", "").isEmpty(); }
    public boolean login(String email, String password) {
        return email.equalsIgnoreCase(sp.getString("email", "")) &&
                password.equals(sp.getString("password", ""));
    }
    public String name() { return sp.getString("name", "Student"); }
    public String email() { return sp.getString("email", ""); }
    public void setLoggedIn(boolean value) { sp.edit().putBoolean("logged_in", value).apply(); }
    public boolean isLoggedIn() { return sp.getBoolean("logged_in", false); }
    public void updatePassword(String password) { sp.edit().putString("password", password).apply(); }
    public void logout() { sp.edit().putBoolean("logged_in", false).apply(); }
}
