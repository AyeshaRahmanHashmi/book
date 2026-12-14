package com.example.myapplication;

import android.app.Application;
import androidx.appcompat.app.AppCompatDelegate;

public class App extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // Apply the saved dark/light choice before any screen is drawn
        AppCompatDelegate.setDefaultNightMode(Prefs.getNightMode(this));
    }
}