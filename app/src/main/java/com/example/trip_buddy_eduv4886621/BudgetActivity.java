package com.example.trip_buddy_eduv4886621;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class BudgetActivity extends AppCompatActivity {
    
    private TextView budgetInfoTextView;
    private Button planTripButton;
    private Button viewBudgetHistoryButton;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_budget);
        
        initializeViews();
        setupClickListeners();
        updateBudgetInfo();
    }
    
    private void initializeViews() {
        budgetInfoTextView = findViewById(R.id.budget_info_text);
        planTripButton = findViewById(R.id.plan_trip_button);
        viewBudgetHistoryButton = findViewById(R.id.view_budget_history_button);
    }
    
    private void setupClickListeners() {
        planTripButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, TripPlanningActivity.class);
            startActivity(intent);
        });
        
        viewBudgetHistoryButton.setOnClickListener(v -> {
            // In a real app, this would show budget history
            budgetInfoTextView.setText("Budget history feature coming soon!");
        });
    }
    
    private void updateBudgetInfo() {
        String info = "Welcome to the Budget Calculator!\n\n" +
                     "• Plan your trips with detailed cost breakdowns\n" +
                     "• Track expenses and activities\n" +
                     "• Get loyalty discounts after 3+ trips\n" +
                     "• Save and manage your travel budgets\n\n" +
                     "Start by planning a new trip!";
        
        budgetInfoTextView.setText(info);
    }
}
