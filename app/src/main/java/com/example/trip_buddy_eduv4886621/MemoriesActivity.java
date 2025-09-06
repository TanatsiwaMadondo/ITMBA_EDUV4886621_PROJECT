package com.example.trip_buddy_eduv4886621;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MemoriesActivity extends AppCompatActivity {
    
    private ListView memoriesListView;
    private TextView noMemoriesTextView;
    private MemoryAdapter memoryAdapter;
    private List<Memory> memories;
    private DatabaseHelper dbHelper;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_memories);
        
        initializeViews();
        setupDatabase();
        loadMemories();
        setupClickListeners();
    }
    
    private void initializeViews() {
        memoriesListView = findViewById(R.id.memories_list_view);
        noMemoriesTextView = findViewById(R.id.no_memories_text);
        memories = new ArrayList<>();
    }
    
    private void setupDatabase() {
        dbHelper = new DatabaseHelper(this);
    }
    
    private void loadMemories() {
        memories.clear();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        String[] projection = {
            DatabaseHelper.COLUMN_ID,
            DatabaseHelper.COLUMN_TITLE,
            DatabaseHelper.COLUMN_DESCRIPTION,
            DatabaseHelper.COLUMN_LOCATION,
            DatabaseHelper.COLUMN_MOOD,
            DatabaseHelper.COLUMN_DATE,
            DatabaseHelper.COLUMN_IMAGE_PATH,
            DatabaseHelper.COLUMN_MUSIC_PATH
        };
        
        Cursor cursor = db.query(
            DatabaseHelper.TABLE_MEMORIES,
            projection,
            null,
            null,
            null,
            null,
            DatabaseHelper.COLUMN_DATE + " DESC"
        );
        
        while (cursor.moveToNext()) {
            Memory memory = new Memory();
            memory.setId(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID)));
            memory.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TITLE)));
            memory.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_DESCRIPTION)));
            memory.setLocation(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_LOCATION)));
            memory.setMood(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_MOOD)));
            memory.setDate(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_DATE)));
            memory.setImagePath(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_IMAGE_PATH)));
            memory.setMusicPath(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_MUSIC_PATH)));
            
            memories.add(memory);
        }
        
        cursor.close();
        
        updateUI();
    }
    
    private void updateUI() {
        if (memories.isEmpty()) {
            memoriesListView.setVisibility(View.GONE);
            noMemoriesTextView.setVisibility(View.VISIBLE);
        } else {
            memoriesListView.setVisibility(View.VISIBLE);
            noMemoriesTextView.setVisibility(View.GONE);
            
            memoryAdapter = new MemoryAdapter(this, memories);
            memoriesListView.setAdapter(memoryAdapter);
        }
    }
    
    private void setupClickListeners() {
        memoriesListView.setOnItemClickListener((parent, view, position, id) -> {
            Memory memory = memories.get(position);
            // Open memory details or edit
            Intent intent = new Intent(this, CreateMemoryActivity.class);
            intent.putExtra("memory_id", memory.getId());
            startActivity(intent);
        });
    }
    
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.memories_menu, menu);
        return true;
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        
        if (id == R.id.action_add_memory) {
            Intent intent = new Intent(this, CreateMemoryActivity.class);
            startActivity(intent);
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        loadMemories();
    }
}
