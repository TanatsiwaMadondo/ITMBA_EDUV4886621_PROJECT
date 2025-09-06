package com.example.trip_buddy_eduv4886621;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    
    private static final String DATABASE_NAME = "tripbuddy.db";
    private static final int DATABASE_VERSION = 1;
    
    // Memories table
    public static final String TABLE_MEMORIES = "memories";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_DESCRIPTION = "description";
    public static final String COLUMN_LOCATION = "location";
    public static final String COLUMN_MOOD = "mood";
    public static final String COLUMN_DATE = "date";
    public static final String COLUMN_IMAGE_PATH = "image_path";
    public static final String COLUMN_MUSIC_PATH = "music_path";
    
    private static final String CREATE_MEMORIES_TABLE = 
        "CREATE TABLE " + TABLE_MEMORIES + " (" +
        COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
        COLUMN_TITLE + " TEXT NOT NULL, " +
        COLUMN_DESCRIPTION + " TEXT, " +
        COLUMN_LOCATION + " TEXT, " +
        COLUMN_MOOD + " TEXT, " +
        COLUMN_DATE + " INTEGER NOT NULL, " +
        COLUMN_IMAGE_PATH + " TEXT, " +
        COLUMN_MUSIC_PATH + " TEXT" +
        ")";
    
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_MEMORIES_TABLE);
    }
    
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MEMORIES);
        onCreate(db);
    }
    
    public long insertMemory(Memory memory) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(COLUMN_TITLE, memory.getTitle());
        values.put(COLUMN_DESCRIPTION, memory.getDescription());
        values.put(COLUMN_LOCATION, memory.getLocation());
        values.put(COLUMN_MOOD, memory.getMood());
        values.put(COLUMN_DATE, memory.getDate());
        values.put(COLUMN_IMAGE_PATH, memory.getImagePath());
        values.put(COLUMN_MUSIC_PATH, memory.getMusicPath());
        
        long id = db.insert(TABLE_MEMORIES, null, values);
        db.close();
        return id;
    }
    
    public boolean updateMemory(Memory memory) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(COLUMN_TITLE, memory.getTitle());
        values.put(COLUMN_DESCRIPTION, memory.getDescription());
        values.put(COLUMN_LOCATION, memory.getLocation());
        values.put(COLUMN_MOOD, memory.getMood());
        values.put(COLUMN_DATE, memory.getDate());
        values.put(COLUMN_IMAGE_PATH, memory.getImagePath());
        values.put(COLUMN_MUSIC_PATH, memory.getMusicPath());
        
        int rowsAffected = db.update(TABLE_MEMORIES, values, 
            COLUMN_ID + " = ?", new String[]{String.valueOf(memory.getId())});
        db.close();
        return rowsAffected > 0;
    }
    
    public boolean deleteMemory(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsAffected = db.delete(TABLE_MEMORIES, 
            COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return rowsAffected > 0;
    }
    
    public Memory getMemory(long id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_MEMORIES, null, 
            COLUMN_ID + " = ?", new String[]{String.valueOf(id)}, 
            null, null, null);
        
        Memory memory = null;
        if (cursor.moveToFirst()) {
            memory = new Memory();
            memory.setId(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            memory.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)));
            memory.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION)));
            memory.setLocation(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCATION)));
            memory.setMood(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MOOD)));
            memory.setDate(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_DATE)));
            memory.setImagePath(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IMAGE_PATH)));
            memory.setMusicPath(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MUSIC_PATH)));
        }
        
        cursor.close();
        db.close();
        return memory;
    }
}
