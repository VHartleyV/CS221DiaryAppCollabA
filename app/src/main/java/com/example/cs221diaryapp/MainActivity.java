package com.example.cs221diaryapp;

import android.Manifest;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    ListView listView;
	NoteStorageHelper storageSystem;

	CustomBaseAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        listView = (ListView) findViewById(R.id.customListView);
		storageSystem = new NoteStorageHelper(this);
		storageSystem.loadList();
		adapter = new CustomBaseAdapter(this, storageSystem.notelist);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent OpenNoteIntent = new Intent(MainActivity.this, OpenNoteActivity.class);
                OpenNoteIntent.putExtra("noteIndex", position);
                MainActivity.this.startActivity(OpenNoteIntent);
            }
        });

        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                NoteStorageHelper.Note note = storageSystem.notelist.get(position);
                storageSystem.deleteNote(note);
                adapter.notifyDataSetChanged();
                return true;
            }
        });
        Button createNoteButton = findViewById(R.id.createNewNoteButton);
        //Button openNoteButton = findViewById(R.id.openNoteButton);
        Button ReminderAlarmButton = findViewById(R.id.ReminderAlarmButton);

        createNoteButton.setOnClickListener(v->{Intent CreateNoteIntent = new Intent(MainActivity.this, CreateNoteActivity.class);
            MainActivity.this.startActivity(CreateNoteIntent);
        });

        ReminderAlarmButton.setOnClickListener(v->{
            Intent ReminderAlarmIntent = new Intent(MainActivity.this, SetNotification.class);
            MainActivity.this.startActivity(ReminderAlarmIntent);
        });
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1001);
        }

        Button startBrowse = findViewById(R.id.startBrowse);
        Button stopBrowse = findViewById(R.id.stopBrowse);
        startBrowse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startService(new Intent(MainActivity.this, MusicService.class));
            }
        });
        stopBrowse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopService(new Intent(MainActivity.this, MusicService.class));
            }
        });

        listView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                return event.getAction() == MotionEvent.ACTION_MOVE;
            }
        });





        /*openNoteButton.setOnClickListener(v->{
            Intent OpenNoteIntent = new Intent(MainActivity.this, OpenNoteActivity.class);
            MainActivity.this.startActivity(OpenNoteIntent);

        });*/

    }
	@Override
	protected void onResume(){
		super.onResume();
		storageSystem.loadList();
		adapter.notifyDataSetChanged();
	}
}
