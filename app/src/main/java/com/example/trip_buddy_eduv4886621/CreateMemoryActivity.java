package com.example.trip_buddy_eduv4886621;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CreateMemoryActivity extends AppCompatActivity {
    
    private EditText titleEditText;
    private EditText descriptionEditText;
    private EditText locationEditText;
    private EditText moodEditText;
    private ImageView memoryImageView;
    private Button addPhotoButton;
    private Button addMusicButton;
    private Button saveMemoryButton;
    
    private DatabaseHelper dbHelper;
    private String imagePath;
    private String musicPath;
    private long memoryId = -1;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_memory);
        
        initializeViews();
        setupDatabase();
        setupClickListeners();
        
        // Check if editing existing memory
        Intent intent = getIntent();
        if (intent.hasExtra("memory_id")) {
            memoryId = intent.getLongExtra("memory_id", -1);
            loadMemory();
        }
    }
    
    private void initializeViews() {
        titleEditText = findViewById(R.id.title_edit_text);
        descriptionEditText = findViewById(R.id.description_edit_text);
        locationEditText = findViewById(R.id.location_edit_text);
        moodEditText = findViewById(R.id.mood_edit_text);
        memoryImageView = findViewById(R.id.memory_image_view);
        addPhotoButton = findViewById(R.id.add_photo_button);
        addMusicButton = findViewById(R.id.add_music_button);
        saveMemoryButton = findViewById(R.id.save_memory_button);
    }
    
    private void setupDatabase() {
        dbHelper = new DatabaseHelper(this);
    }
    
    private void setupClickListeners() {
        addPhotoButton.setOnClickListener(v -> addPhoto());
        addMusicButton.setOnClickListener(v -> addMusic());
        saveMemoryButton.setOnClickListener(v -> saveMemory());
    }
    
    private void loadMemory() {
        if (memoryId != -1) {
            Memory memory = dbHelper.getMemory(memoryId);
            if (memory != null) {
                titleEditText.setText(memory.getTitle());
                descriptionEditText.setText(memory.getDescription());
                locationEditText.setText(memory.getLocation());
                moodEditText.setText(memory.getMood());
                imagePath = memory.getImagePath();
                musicPath = memory.getMusicPath();
                
                // Load image if available
                if (imagePath != null && !imagePath.isEmpty()) {
                    // In a real app, you would load the image here
                    memoryImageView.setImageResource(R.drawable.ic_gallery);
                }
            }
        }
    }
    
    private void addPhoto() {
        // In a real app, this would open the gallery or camera
        Toast.makeText(this, "Photo selection not implemented in this demo", Toast.LENGTH_SHORT).show();
        imagePath = "demo_image_path";
        memoryImageView.setImageResource(R.drawable.ic_gallery);
    }
    
    private void addMusic() {
        // In a real app, this would open the music picker
        Toast.makeText(this, "Music selection not implemented in this demo", Toast.LENGTH_SHORT).show();
        musicPath = "demo_music_path";
    }
    
    private void saveMemory() {
        String title = titleEditText.getText().toString().trim();
        String description = descriptionEditText.getText().toString().trim();
        String location = locationEditText.getText().toString().trim();
        String mood = moodEditText.getText().toString().trim();
        
        if (TextUtils.isEmpty(title)) {
            Toast.makeText(this, "Please enter a title", Toast.LENGTH_SHORT).show();
            return;
        }
        
        Memory memory = new Memory();
        memory.setTitle(title);
        memory.setDescription(description);
        memory.setLocation(location);
        memory.setMood(mood);
        memory.setDate(System.currentTimeMillis());
        memory.setImagePath(imagePath);
        memory.setMusicPath(musicPath);
        
        if (memoryId != -1) {
            // Update existing memory
            memory.setId(memoryId);
            if (dbHelper.updateMemory(memory)) {
                Toast.makeText(this, "Memory updated successfully!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Failed to update memory", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Create new memory
            long id = dbHelper.insertMemory(memory);
            if (id != -1) {
                Toast.makeText(this, "Memory saved successfully!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Failed to save memory", Toast.LENGTH_SHORT).show();
            }
        }
        
        finish();
    }
    
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.create_memory_menu, menu);
        return true;
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        
        if (id == R.id.action_save) {
            saveMemory();
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }
}
