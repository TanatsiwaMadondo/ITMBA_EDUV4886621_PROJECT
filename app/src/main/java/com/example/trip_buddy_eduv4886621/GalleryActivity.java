package com.example.trip_buddy_eduv4886621;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.GridView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class GalleryActivity extends AppCompatActivity {
    
    private GridView galleryGridView;
    private TextView noPhotosTextView;
    private GalleryAdapter galleryAdapter;
    private List<Memory> memories;
    private DatabaseHelper dbHelper;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gallery);
        
        initializeViews();
        setupDatabase();
        loadMemories();
        setupClickListeners();
    }
    
    private void initializeViews() {
        galleryGridView = findViewById(R.id.gallery_grid_view);
        noPhotosTextView = findViewById(R.id.no_photos_text);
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
            DatabaseHelper.COLUMN_IMAGE_PATH,
            DatabaseHelper.COLUMN_MUSIC_PATH
        };
        
        String selection = DatabaseHelper.COLUMN_IMAGE_PATH + " IS NOT NULL AND " + 
                          DatabaseHelper.COLUMN_IMAGE_PATH + " != ''";
        
        Cursor cursor = db.query(
            DatabaseHelper.TABLE_MEMORIES,
            projection,
            selection,
            null,
            null,
            null,
            DatabaseHelper.COLUMN_DATE + " DESC"
        );
        
        while (cursor.moveToNext()) {
            Memory memory = new Memory();
            memory.setId(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID)));
            memory.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TITLE)));
            memory.setImagePath(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_IMAGE_PATH)));
            memory.setMusicPath(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_MUSIC_PATH)));
            
            memories.add(memory);
        }
        
        cursor.close();
        
        updateUI();
    }
    
    private void updateUI() {
        if (memories.isEmpty()) {
            galleryGridView.setVisibility(View.GONE);
            noPhotosTextView.setVisibility(View.VISIBLE);
        } else {
            galleryGridView.setVisibility(View.VISIBLE);
            noPhotosTextView.setVisibility(View.GONE);
            
            galleryAdapter = new GalleryAdapter(this, memories);
            galleryGridView.setAdapter(galleryAdapter);
        }
    }
    
    private void setupClickListeners() {
        galleryGridView.setOnItemClickListener((parent, view, position, id) -> {
            Memory memory = memories.get(position);
            Intent intent = new Intent(this, FullScreenImageActivity.class);
            intent.putExtra("memory_id", memory.getId());
            intent.putExtra("image_path", memory.getImagePath());
            intent.putExtra("music_path", memory.getMusicPath());
            intent.putExtra("title", memory.getTitle());
            startActivity(intent);
        });
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        loadMemories();
    }
}
