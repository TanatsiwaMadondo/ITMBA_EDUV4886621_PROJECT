package com.example.trip_buddy_eduv4886621;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class BudgetSummaryActivity extends AppCompatActivity {
    
    private TextView destinationTextView;
    private TextView dateRangeTextView;
    private TextView notesTextView;
    private TextView subtotalTextView;
    private TextView discountTextView;
    private TextView totalTextView;
    private Button saveTripButton;
    
    private String destination;
    private long startDate;
    private long endDate;
    private String notes;
    private double subtotal;
    private double discount = 0;
    private double total;
    private boolean isLoyaltyDiscountApplied = false;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_budget_summary);
        
        initializeViews();
        getIntentData();
        calculateBudget();
        updateUI();
        setupClickListeners();
    }
    
    private void initializeViews() {
        destinationTextView = findViewById(R.id.destination_text);
        dateRangeTextView = findViewById(R.id.date_range_text);
        notesTextView = findViewById(R.id.notes_text);
        subtotalTextView = findViewById(R.id.subtotal_text);
        discountTextView = findViewById(R.id.discount_text);
        totalTextView = findViewById(R.id.total_text);
        saveTripButton = findViewById(R.id.save_trip_button);
    }
    
    private void getIntentData() {
        Intent intent = getIntent();
        destination = intent.getStringExtra("destination");
        startDate = intent.getLongExtra("start_date", 0);
        endDate = intent.getLongExtra("end_date", 0);
        notes = intent.getStringExtra("notes");
        subtotal = intent.getDoubleExtra("subtotal", 0);
    }
    
    private void calculateBudget() {
        // Check for loyalty discount
        SharedPreferences prefs = getSharedPreferences("tripbuddy_prefs", MODE_PRIVATE);
        int tripCount = prefs.getInt("trip_count", 0);
        
        if (tripCount >= 3) {
            discount = subtotal * 0.10; // 10% discount
            isLoyaltyDiscountApplied = true;
        }
        
        total = subtotal - discount;
    }
    
    private void updateUI() {
        destinationTextView.setText(destination);
        
        // Format date range
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
        String startDateStr = sdf.format(new Date(startDate));
        String endDateStr = sdf.format(new Date(endDate));
        dateRangeTextView.setText(startDateStr + " - " + endDateStr);
        
        if (notes != null && !notes.trim().isEmpty()) {
            notesTextView.setText(notes);
        } else {
            notesTextView.setText("No additional notes");
        }
        
        subtotalTextView.setText("$" + String.format("%.2f", subtotal));
        
        if (isLoyaltyDiscountApplied) {
            discountTextView.setText("-$" + String.format("%.2f", discount) + " (10% Loyalty Discount)");
            discountTextView.setTextColor(getResources().getColor(R.color.success_green));
        } else {
            discountTextView.setText("$0.00");
            discountTextView.setTextColor(getResources().getColor(R.color.text_secondary_light));
        }
        
        totalTextView.setText("$" + String.format("%.2f", total));
    }
    
    private void setupClickListeners() {
        saveTripButton.setOnClickListener(v -> saveTrip());
    }
    
    private void saveTrip() {
        // Save trip to SharedPreferences
        SharedPreferences prefs = getSharedPreferences("tripbuddy_prefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        
        // Increment trip count
        int tripCount = prefs.getInt("trip_count", 0);
        editor.putInt("trip_count", tripCount + 1);
        
        // Save trip details
        String tripKey = "trip_" + System.currentTimeMillis();
        editor.putString(tripKey + "_destination", destination);
        editor.putLong(tripKey + "_start_date", startDate);
        editor.putLong(tripKey + "_end_date", endDate);
        editor.putString(tripKey + "_notes", notes);
        editor.putFloat(tripKey + "_subtotal", (float) subtotal);
        editor.putFloat(tripKey + "_discount", (float) discount);
        editor.putFloat(tripKey + "_total", (float) total);
        editor.putBoolean(tripKey + "_loyalty_discount", isLoyaltyDiscountApplied);
        
        editor.apply();
        
        Toast.makeText(this, "Trip saved successfully!", Toast.LENGTH_SHORT).show();
        
        // Navigate back to home
        Intent intent = new Intent(this, HomeActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}