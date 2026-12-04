package com.example.cs221diaryapp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import java.util.ArrayList;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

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
        Button createNoteButton = findViewById(R.id.createNewNoteButton);
        //Button openNoteButton = findViewById(R.id.openNoteButton);

        createNoteButton.setOnClickListener(v->{Intent CreateNoteIntent = new Intent(MainActivity.this, CreateNoteActivity.class);
            MainActivity.this.startActivity(CreateNoteIntent);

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
