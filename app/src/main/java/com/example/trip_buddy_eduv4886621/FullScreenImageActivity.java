package com.example.trip_buddy_eduv4886621;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class FullScreenImageActivity extends AppCompatActivity {
    
    private ImageView fullScreenImageView;
    private TextView titleTextView;
    private Button playMusicButton;
    private Button pauseMusicButton;
    private Button stopMusicButton;
    
    private MediaPlayer mediaPlayer;
    private String imagePath;
    private String musicPath;
    private String title;
    private boolean isMusicPlaying = false;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_full_screen_image);
        
        initializeViews();
        getIntentData();
        setupClickListeners();
        loadImage();
    }
    
    private void initializeViews() {
        fullScreenImageView = findViewById(R.id.full_screen_image);
        titleTextView = findViewById(R.id.title_text);
        playMusicButton = findViewById(R.id.play_music_button);
        pauseMusicButton = findViewById(R.id.pause_music_button);
        stopMusicButton = findViewById(R.id.stop_music_button);
    }
    
    private void getIntentData() {
        Intent intent = getIntent();
        imagePath = intent.getStringExtra("image_path");
        musicPath = intent.getStringExtra("music_path");
        title = intent.getStringExtra("title");
    }
    
    private void setupClickListeners() {
        playMusicButton.setOnClickListener(v -> playMusic());
        pauseMusicButton.setOnClickListener(v -> pauseMusic());
        stopMusicButton.setOnClickListener(v -> stopMusic());
        
        // Hide/show music controls based on availability
        if (musicPath == null || musicPath.isEmpty()) {
            playMusicButton.setVisibility(View.GONE);
            pauseMusicButton.setVisibility(View.GONE);
            stopMusicButton.setVisibility(View.GONE);
        }
    }
    
    private void loadImage() {
        titleTextView.setText(title != null ? title : "Memory");
        
        if (imagePath != null && !imagePath.isEmpty()) {
            Glide.with(this)
                .load(imagePath)
                .placeholder(R.drawable.ic_gallery)
                .into(fullScreenImageView);
        } else {
            fullScreenImageView.setImageResource(R.drawable.ic_gallery);
        }
    }
    
    private void playMusic() {
        if (musicPath != null && !musicPath.isEmpty()) {
            try {
                if (mediaPlayer == null) {
                    // In a real app, you would load the actual music file
                    // For demo purposes, we'll just show a toast
                    Toast.makeText(this, "Music playback not implemented in demo", Toast.LENGTH_SHORT).show();
                } else {
                    mediaPlayer.start();
                    isMusicPlaying = true;
                    updateMusicControls();
                }
            } catch (Exception e) {
                Toast.makeText(this, "Error playing music", Toast.LENGTH_SHORT).show();
            }
        }
    }
    
    private void pauseMusic() {
        if (mediaPlayer != null && isMusicPlaying) {
            mediaPlayer.pause();
            isMusicPlaying = false;
            updateMusicControls();
        }
    }
    
    private void stopMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
            isMusicPlaying = false;
            updateMusicControls();
        }
    }
    
    private void updateMusicControls() {
        if (isMusicPlaying) {
            playMusicButton.setVisibility(View.GONE);
            pauseMusicButton.setVisibility(View.VISIBLE);
            stopMusicButton.setVisibility(View.VISIBLE);
        } else {
            playMusicButton.setVisibility(View.VISIBLE);
            pauseMusicButton.setVisibility(View.GONE);
            stopMusicButton.setVisibility(View.GONE);
        }
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
    
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
