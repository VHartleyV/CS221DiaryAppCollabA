package com.example.cs221diaryapp;

import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class OpenNoteActivity extends AppCompatActivity {
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_open_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(
                    systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    systemBars.bottom);
            return insets;
        });

        EditText noteTitle = findViewById(R.id.NoteTitle);
        TextView noteContent = findViewById(R.id.Main_Text);
        ImageView noteImage = findViewById(R.id.Image);
        ToggleButton playPauseBtn = findViewById(R.id.togglePlayPauseBtn);
        Button backBtn = findViewById(R.id.backBtn);

        ///Load Notes
        NoteStorageHelper storageSystem = new NoteStorageHelper(this);
        storageSystem.loadList();

        ///Get note index
        int noteIndex = getIntent().getIntExtra("noteIndex", -1);

        if (noteIndex >= 0 && noteIndex < storageSystem.notelist.size()) {

            NoteStorageHelper.Note note = storageSystem.notelist.get(noteIndex);

            ///Display note contents
            noteTitle.setText(note.title);
            noteContent.setText(note.content);

            ///Check that note has image and display
            if (note.img != null) {
                noteImage.setImageURI(Uri.parse(note.img));
            }

            ///Check that note has audio and display
            if (note.audio != null) {
                mediaPlayer = MediaPlayer.create(this, Uri.parse(note.audio));
            } else {
                ///deactivate play button if no audio
                playPauseBtn.setEnabled(false);
            }
        }

        ///Button to play or pause music
        playPauseBtn.setOnClickListener(v -> {
            if (mediaPlayer == null) {
                return;
            }

            if (mediaPlayer.isPlaying()) {
                mediaPlayer.pause();

            } else {
                mediaPlayer.start();
            }
        });

        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent backtomain = new Intent(OpenNoteActivity.this, MainActivity.class);
                startActivity(backtomain);
            }
        });

        Button startBrowseOpenNote = findViewById(R.id.startBrowseOpenNote);
        Button stopBrowseOpenNote = findViewById(R.id.stopBrowseOpenNote);
        startBrowseOpenNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startService(new Intent(OpenNoteActivity.this, MusicService.class));
            }
        });
        stopBrowseOpenNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopService(new Intent(OpenNoteActivity.this, MusicService.class));
            }
        });
    }
    @Override
    protected void onDestroy() {

        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        super.onDestroy();
    }


}


