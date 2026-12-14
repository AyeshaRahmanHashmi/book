package com.example.myapplication;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.materialswitch.MaterialSwitch;
import java.util.Calendar;

/** Screen 1: welcome, name dialog, navigation, dark mode switch. */
public class HomeActivity extends AppCompatActivity {

    private TextView welcomeText, countText;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        db = new DatabaseHelper(this);
        if (!Prefs.isSeeded(this)) {
            db.insertBook("The Cruel Prince", "Holly Black", "res:book1");
            db.insertBook("Fourth Wing", "Rebacca Yarros", "res:book2");
            db.insertBook("Six of Crows", "Leigh Burdago", "res:book3");
            Prefs.setSeeded(this);
        }
        welcomeText = findViewById(R.id.welcomeText);
        countText = findViewById(R.id.countText);
        MaterialSwitch darkSwitch = findViewById(R.id.darkSwitch);

        // Dark mode switch (state is saved in SharedPreferences)
        boolean isDark = (getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK)
                == Configuration.UI_MODE_NIGHT_YES;
        darkSwitch.setChecked(isDark);
        darkSwitch.setOnCheckedChangeListener((button, checked) -> {
            int mode = checked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO;
            Prefs.setNightMode(this, mode);
            AppCompatDelegate.setDefaultNightMode(mode);
        });

        // Navigation with explicit Intents
        findViewById(R.id.btnLibrary).setOnClickListener(v ->
                startActivity(new Intent(this, LibraryActivity.class)));
        findViewById(R.id.btnAdd).setOnClickListener(v ->
                startActivity(new Intent(this, AddBookActivity.class)));

        welcomeText.setOnClickListener(v -> askForName()); // tap the greeting to change your name
        if (Prefs.getName(this) == null) askForName();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateTexts();
    }

    private void updateTexts() {
        int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
        String greeting = hour < 12 ? "Good morning" : hour < 18 ? "Good afternoon" : "Good evening";
        String name = Prefs.getName(this);
        welcomeText.setText(name == null ? "Welcome" : greeting + ", " + name);

        int n = db.countBooks();
        countText.setText(n == 0
                ? "Your shelf is empty. Add your first book!"
                : n + (n == 1 ? " book" : " books") + " on your shelf");
    }

    private void askForName() {
        EditText input = new EditText(this);
        input.setHint("Your name");
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_WORDS);
        String current = Prefs.getName(this);
        if (current != null) input.setText(current);

        int pad = (int) (20 * getResources().getDisplayMetrics().density);
        FrameLayout box = new FrameLayout(this);
        box.setPadding(pad, pad / 2, pad, 0);
        box.addView(input);

        new MaterialAlertDialogBuilder(this)
                .setTitle("What's your name?")
                .setView(box)
                .setPositiveButton("Save", (d, w) -> {
                    String name = input.getText().toString().trim();
                    if (!name.isEmpty()) Prefs.setName(this, name);
                    updateTexts();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}