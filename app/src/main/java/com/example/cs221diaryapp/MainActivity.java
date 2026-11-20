package com.example.cs221diaryapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewTreeLifecycleOwner;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        Button createNoteButton = findViewById(R.id.createNewNoteButton);
        Button openNoteButton = findViewById(R.id.openNoteButton);

        createNoteButton.setOnClickListener(v->{
            Intent CreateNoteIntent = new Intent(MainActivity.this, CreateNoteActivity.class);
            MainActivity.this.startActivity(CreateNoteIntent);

        });
        openNoteButton.setOnClickListener(v->{
            Intent OpenNoteIntent = new Intent(MainActivity.this, OpenNoteActivity.class);
            MainActivity.this.startActivity(OpenNoteIntent);

        });

    }
}