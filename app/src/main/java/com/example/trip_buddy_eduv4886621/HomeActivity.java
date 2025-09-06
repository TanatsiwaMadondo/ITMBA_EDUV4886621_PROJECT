package com.example.trip_buddy_eduv4886621;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class HomeActivity extends AppCompatActivity {
    
    private TextView welcomeTextView;
    private CardView planTripCard;
    private CardView memoriesCard;
    private CardView galleryCard;
    private CardView budgetCard;
    private CardView settingsCard;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        
        initializeViews();
        setupClickListeners();
        updateWelcomeMessage();
    }
    
    private void initializeViews() {
        welcomeTextView = findViewById(R.id.welcome_text);
        planTripCard = findViewById(R.id.plan_trip_card);
        memoriesCard = findViewById(R.id.memories_card);
        galleryCard = findViewById(R.id.gallery_card);
        budgetCard = findViewById(R.id.budget_card);
        settingsCard = findViewById(R.id.settings_card);
    }
    
    private void setupClickListeners() {
        planTripCard.setOnClickListener(v -> {
            Intent intent = new Intent(this, TripPlanningActivity.class);
            startActivity(intent);
        });
        
        memoriesCard.setOnClickListener(v -> {
            Intent intent = new Intent(this, MemoriesActivity.class);
            startActivity(intent);
        });
        
        galleryCard.setOnClickListener(v -> {
            Intent intent = new Intent(this, GalleryActivity.class);
            startActivity(intent);
        });
        
        budgetCard.setOnClickListener(v -> {
            Intent intent = new Intent(this, BudgetActivity.class);
            startActivity(intent);
        });
        
        settingsCard.setOnClickListener(v -> {
            Intent intent = new Intent(this, SettingsActivity.class);
            startActivity(intent);
        });
    }
    
    private void updateWelcomeMessage() {
        SharedPreferences prefs = getSharedPreferences("tripbuddy_prefs", MODE_PRIVATE);
        String username = prefs.getString("username", "Traveler");
        welcomeTextView.setText(getString(R.string.welcome_message, username));
    }
    
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.home_menu, menu);
        return true;
    }
    
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        
        if (id == R.id.action_settings) {
            Intent intent = new Intent(this, SettingsActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.action_logout) {
            logout();
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }
    
    private void logout() {
        SharedPreferences prefs = getSharedPreferences("tripbuddy_prefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean("is_logged_in", false);
        editor.remove("username");
        editor.apply();
        
        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}

