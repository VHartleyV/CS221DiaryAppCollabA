package com.example.cs221diaryapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewTreeLifecycleOwner;

public class MainActivity extends AppCompatActivity {
    String pictureList[] = {"Deer", "Squirrel"};
    int[] myImages = {R.drawable.deer, R.drawable.squirrels};

    ListView listView;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        listView = (ListView) findViewById(R.id.customListView);
        CustomBaseAdapter customBaseAdapter = new CustomBaseAdapter(getApplicationContext(), pictureList, myImages);
        listView.setAdapter(customBaseAdapter);

        Button createNoteButton = findViewById(R.id.createNewNoteButton);
        //Button openNoteButton = findViewById(R.id.openNoteButton);

        createNoteButton.setOnClickListener(v->{
            Intent CreateNoteIntent = new Intent(MainActivity.this, CreateNoteActivity.class);
            MainActivity.this.startActivity(CreateNoteIntent);

        });

        /*openNoteButton.setOnClickListener(v->{
            Intent OpenNoteIntent = new Intent(MainActivity.this, OpenNoteActivity.class);
            MainActivity.this.startActivity(OpenNoteIntent);

        });*/

    }
}