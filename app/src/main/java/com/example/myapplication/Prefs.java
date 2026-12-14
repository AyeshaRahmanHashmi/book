package com.example.myapplication;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatDelegate;

public class Prefs {

    public static boolean isSeeded(Context c) { return sp(c).getBoolean("seeded", false); }
    public static void setSeeded(Context c) { sp(c).edit().putBoolean("seeded", true).apply(); }
    private static SharedPreferences sp(Context c) {
        return c.getSharedPreferences("library_prefs", Context.MODE_PRIVATE);
    }
    public static String getName(Context c) { return sp(c).getString("name", null); }

    public static void setName(Context c, String name) { sp(c).edit().putString("name", name).apply(); }

    public static int getNightMode(Context c) {
        return sp(c).getInt("night_mode", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
    }

    public static void setNightMode(Context c, int mode) { sp(c).edit().putInt("night_mode", mode).apply(); }
}