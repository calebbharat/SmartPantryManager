package com.example.smartpantrymanager;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    private Switch switchReminders;
    private Switch switchCompactDisplay;
    private SharedPreferences preferences;

    private static final String PREFS_NAME = "SmartPantrySettings";
    private static final String KEY_REMINDERS = "pantry_reminders";
    private static final String KEY_COMPACT_DISPLAY = "compact_display";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        switchReminders = findViewById(R.id.switchReminders);
        switchCompactDisplay = findViewById(R.id.switchCompactDisplay);
        Button btnSettingsBack = findViewById(R.id.btnSettingsBack);

        preferences = getSharedPreferences(
                PREFS_NAME,
                MODE_PRIVATE
        );

        // Restore previously saved preferences.
        switchReminders.setChecked(
                preferences.getBoolean(KEY_REMINDERS, false)
        );

        switchCompactDisplay.setChecked(
                preferences.getBoolean(KEY_COMPACT_DISPLAY, false)
        );

        // Save the reminder preference when it changes.
        switchReminders.setOnCheckedChangeListener((buttonView, isChecked) -> {
            preferences.edit()
                    .putBoolean(KEY_REMINDERS, isChecked)
                    .apply();
        });

        // Save the compact display preference when it changes.
        switchCompactDisplay.setOnCheckedChangeListener((buttonView, isChecked) -> {
            preferences.edit()
                    .putBoolean(KEY_COMPACT_DISPLAY, isChecked)
                    .apply();
        });

        // Return to the previous screen.
        btnSettingsBack.setOnClickListener(view -> finish());
    }
}