package com.example.instagram;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.example.instagram.utils.SessionManager;
import com.google.android.material.switchmaterial.SwitchMaterial;

public class SettingsActivity extends AppCompatActivity {

    private ImageButton btnSettingsBack;
    private SwitchMaterial switchDarkMode;
    private TextView btnEditProfileDummy, btnLogOut;

    private static final String PREFS_NAME = "instagram_prefs";
    private static final String KEY_DARK_MODE = "is_dark_mode";

    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        btnSettingsBack = findViewById(R.id.btnSettingsBack);
        switchDarkMode = findViewById(R.id.switchDarkMode);
        btnEditProfileDummy = findViewById(R.id.btnEditProfileDummy);
        btnLogOut = findViewById(R.id.btnLogOut);

        // Load correct switch state
        boolean isDarkMode = sharedPreferences.getBoolean(KEY_DARK_MODE, false);
        switchDarkMode.setChecked(isDarkMode);

        btnSettingsBack.setOnClickListener(v -> finish());

        // Dummy Edit Profile Action
        btnEditProfileDummy.setOnClickListener(v -> {
            Toast.makeText(this, "Edit Profile clicked", Toast.LENGTH_SHORT).show();
        });

        // Dark Mode Toggle Logic
        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean(KEY_DARK_MODE, isChecked);
            editor.apply();

            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
        });

        // Log Out Logic
        btnLogOut.setOnClickListener(v -> {
            SessionManager sessionManager = new SessionManager(this);
            sessionManager.clearSession();

            // Reroute back to Login, clearing the activity backstack
            Intent intent = new Intent(SettingsActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
