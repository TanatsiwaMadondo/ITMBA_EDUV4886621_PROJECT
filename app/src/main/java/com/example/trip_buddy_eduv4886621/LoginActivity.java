package com.example.trip_buddy_eduv4886621;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    
    private EditText usernameEditText;
    private EditText passwordEditText;
    private Button loginButton;
    private Button registerButton;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        
        initializeViews();
        setupClickListeners();
    }
    
    private void initializeViews() {
        usernameEditText = findViewById(R.id.username_edit_text);
        passwordEditText = findViewById(R.id.password_edit_text);
        loginButton = findViewById(R.id.login_button);
        registerButton = findViewById(R.id.register_button);
    }
    
    private void setupClickListeners() {
        loginButton.setOnClickListener(v -> handleLogin());
        registerButton.setOnClickListener(v -> handleRegister());
    }
    
    private void handleLogin() {
        String username = usernameEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();
        
        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, getString(R.string.field_required), Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Simple validation - in a real app, this would check against a database
        if (isValidCredentials(username, password)) {
            saveLoginState(username);
            navigateToHome();
        } else {
            Toast.makeText(this, getString(R.string.login_error), Toast.LENGTH_SHORT).show();
        }
    }
    
    private void handleRegister() {
        String username = usernameEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();
        
        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, getString(R.string.field_required), Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Simple registration - in a real app, this would save to a database
        saveLoginState(username);
        Toast.makeText(this, "Registration successful! Welcome to TripBuddy!", Toast.LENGTH_LONG).show();
        navigateToHome();
    }
    
    private boolean isValidCredentials(String username, String password) {
        // Simple validation - in a real app, this would check against a database
        return username.length() >= 3 && password.length() >= 6;
    }
    
    private void saveLoginState(String username) {
        SharedPreferences prefs = getSharedPreferences("tripbuddy_prefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean("is_logged_in", true);
        editor.putString("username", username);
        editor.apply();
    }
    
    private void navigateToHome() {
        Intent intent = new Intent(this, HomeActivity.class);
        startActivity(intent);
        finish();
    }
}

