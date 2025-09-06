package com.example.trip_buddy_eduv4886621;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TripPlanningActivity extends AppCompatActivity {
    
    private EditText destinationEditText;
    private EditText startDateEditText;
    private EditText endDateEditText;
    private EditText notesEditText;
    private LinearLayout activitiesContainer;
    private LinearLayout customExpensesContainer;
    private EditText customExpenseNameEditText;
    private EditText customExpenseAmountEditText;
    private Button addCustomExpenseButton;
    private Button calculateBudgetButton;
    
    private Calendar startDate;
    private Calendar endDate;
    private List<CustomExpense> customExpenses;
    private List<Activity> selectedActivities;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_planning);
        
        initializeViews();
        setupClickListeners();
        setupActivities();
        customExpenses = new ArrayList<>();
        selectedActivities = new ArrayList<>();
    }
    
    private void initializeViews() {
        destinationEditText = findViewById(R.id.destination_edit_text);
        startDateEditText = findViewById(R.id.start_date_edit_text);
        endDateEditText = findViewById(R.id.end_date_edit_text);
        notesEditText = findViewById(R.id.notes_edit_text);
        activitiesContainer = findViewById(R.id.activities_container);
        customExpensesContainer = findViewById(R.id.custom_expenses_container);
        customExpenseNameEditText = findViewById(R.id.custom_expense_name_edit_text);
        customExpenseAmountEditText = findViewById(R.id.custom_expense_amount_edit_text);
        addCustomExpenseButton = findViewById(R.id.add_custom_expense_button);
        calculateBudgetButton = findViewById(R.id.calculate_budget_button);
    }
    
    private void setupClickListeners() {
        startDateEditText.setOnClickListener(v -> showDatePicker(true));
        endDateEditText.setOnClickListener(v -> showDatePicker(false));
        
        addCustomExpenseButton.setOnClickListener(v -> addCustomExpense());
        calculateBudgetButton.setOnClickListener(v -> calculateBudget());
    }
    
    private void setupActivities() {
        String[] activityNames = {
            getString(R.string.sightseeing),
            getString(R.string.hiking),
            getString(R.string.dining),
            getString(R.string.museum_tours),
            getString(R.string.shopping),
            getString(R.string.transportation),
            getString(R.string.accommodation)
        };
        
        double[] activityCosts = {50.0, 30.0, 40.0, 25.0, 100.0, 80.0, 120.0};
        
        for (int i = 0; i < activityNames.length; i++) {
            CheckBox checkBox = new CheckBox(this);
            checkBox.setText(activityNames[i] + " - $" + activityCosts[i]);
            checkBox.setTag(new Activity(activityNames[i], activityCosts[i]));
            checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                Activity activity = (Activity) buttonView.getTag();
                if (isChecked) {
                    selectedActivities.add(activity);
                } else {
                    selectedActivities.remove(activity);
                }
            });
            activitiesContainer.addView(checkBox);
        }
    }
    
    private void showDatePicker(boolean isStartDate) {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    Calendar selectedDate = Calendar.getInstance();
                    selectedDate.set(year, month, dayOfMonth);
                    
                    if (isStartDate) {
                        startDate = selectedDate;
                        startDateEditText.setText(formatDate(selectedDate));
                    } else {
                        endDate = selectedDate;
                        endDateEditText.setText(formatDate(selectedDate));
                    }
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));
        
        datePickerDialog.show();
    }
    
    private String formatDate(Calendar calendar) {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
        return sdf.format(calendar.getTime());
    }
    
    private void addCustomExpense() {
        String name = customExpenseNameEditText.getText().toString().trim();
        String amountStr = customExpenseAmountEditText.getText().toString().trim();
        
        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(amountStr)) {
            Toast.makeText(this, getString(R.string.field_required), Toast.LENGTH_SHORT).show();
            return;
        }
        
        try {
            double amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                Toast.makeText(this, getString(R.string.amount_must_be_positive), Toast.LENGTH_SHORT).show();
                return;
            }
            
            CustomExpense expense = new CustomExpense(name, amount);
            customExpenses.add(expense);
            
            // Add to UI
            addCustomExpenseToUI(expense);
            
            // Clear input fields
            customExpenseNameEditText.setText("");
            customExpenseAmountEditText.setText("");
            
        } catch (NumberFormatException e) {
            Toast.makeText(this, getString(R.string.invalid_amount), Toast.LENGTH_SHORT).show();
        }
    }
    
    private void addCustomExpenseToUI(CustomExpense expense) {
        LinearLayout expenseLayout = new LinearLayout(this);
        expenseLayout.setOrientation(LinearLayout.HORIZONTAL);
        expenseLayout.setPadding(0, 8, 0, 8);
        
        TextView expenseText = new TextView(this);
        expenseText.setText(expense.getName() + " - $" + String.format("%.2f", expense.getAmount()));
        expenseText.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        
        Button removeButton = new Button(this);
        removeButton.setText("Remove");
        removeButton.setOnClickListener(v -> {
            customExpenses.remove(expense);
            customExpensesContainer.removeView(expenseLayout);
        });
        
        expenseLayout.addView(expenseText);
        expenseLayout.addView(removeButton);
        customExpensesContainer.addView(expenseLayout);
    }
    
    private void calculateBudget() {
        if (TextUtils.isEmpty(destinationEditText.getText().toString().trim())) {
            Toast.makeText(this, "Please enter a destination", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (startDate == null || endDate == null) {
            Toast.makeText(this, getString(R.string.select_dates), Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (selectedActivities.isEmpty() && customExpenses.isEmpty()) {
            Toast.makeText(this, getString(R.string.select_activity), Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Calculate total
        double total = 0;
        for (Activity activity : selectedActivities) {
            total += activity.getCost();
        }
        for (CustomExpense expense : customExpenses) {
            total += expense.getAmount();
        }
        
        // Pass data to BudgetSummaryActivity
        Intent intent = new Intent(this, BudgetSummaryActivity.class);
        intent.putExtra("destination", destinationEditText.getText().toString().trim());
        intent.putExtra("start_date", startDate.getTimeInMillis());
        intent.putExtra("end_date", endDate.getTimeInMillis());
        intent.putExtra("notes", notesEditText.getText().toString().trim());
        intent.putExtra("subtotal", total);
        intent.putExtra("activities", selectedActivities.toArray(new Activity[0]));
        intent.putExtra("custom_expenses", customExpenses.toArray(new CustomExpense[0]));
        startActivity(intent);
    }
    
    // Inner classes for data models
    public static class Activity {
        private String name;
        private double cost;
        
        public Activity(String name, double cost) {
            this.name = name;
            this.cost = cost;
        }
        
        public String getName() { return name; }
        public double getCost() { return cost; }
    }
    
    public static class CustomExpense {
        private String name;
        private double amount;
        
        public CustomExpense(String name, double amount) {
            this.name = name;
            this.amount = amount;
        }
        
        public String getName() { return name; }
        public double getAmount() { return amount; }
    }
}

