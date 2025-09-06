package com.example.trip_buddy_eduv4886621;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class SettingsActivity extends AppCompatActivity {
    
    private Switch themeSwitch;
    private Switch musicSwitch;
    private TextView logoutTextView;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        
        initializeViews();
        loadSettings();
        setupClickListeners();
    }
    
    private void initializeViews() {
        themeSwitch = findViewById(R.id.theme_switch);
        musicSwitch = findViewById(R.id.music_switch);
        logoutTextView = findViewById(R.id.logout_text);
    }
    
    private void loadSettings() {
        SharedPreferences prefs = getSharedPreferences("tripbuddy_prefs", MODE_PRIVATE);
        
        // Load theme setting
        boolean isDarkTheme = prefs.getBoolean("dark_theme", false);
        themeSwitch.setChecked(isDarkTheme);
        
        // Load music setting
        boolean isMusicEnabled = prefs.getBoolean("music_enabled", true);
        musicSwitch.setChecked(isMusicEnabled);
    }
    
    private void setupClickListeners() {
        themeSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            SharedPreferences prefs = getSharedPreferences("tripbuddy_prefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putBoolean("dark_theme", isChecked);
            editor.apply();
            
            // Apply theme immediately
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
        });
        
        musicSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            SharedPreferences prefs = getSharedPreferences("tripbuddy_prefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putBoolean("music_enabled", isChecked);
            editor.apply();
        });
        
        logoutTextView.setOnClickListener(v -> logout());
    }
    
    private void logout() {
        SharedPreferences prefs = getSharedPreferences("tripbuddy_prefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean("is_logged_in", false);
        editor.remove("username");
        editor.apply();
        
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
