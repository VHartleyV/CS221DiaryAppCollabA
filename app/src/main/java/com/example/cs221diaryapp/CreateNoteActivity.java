package com.example.cs221diaryapp;

import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import com.example.cs221diaryapp.NoteStorageHelper;
import com.example.cs221diaryapp.NoteStorageHelper.Note;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class CreateNoteActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private ImageView imagePreview;
    private SeekBar audioSeekBar;
    private Handler handler = new Handler();
    private Uri userImage;
    private Uri userAudio;

    public boolean alreadyPlaying;


    private ActivityResultLauncher<String[]> selectImage;
    private ActivityResultLauncher<String[]> selectAudio;
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_create_note);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button uploadImageButton = findViewById(R.id.uploadImageBtn);
        Button uploadAudioButton = findViewById(R.id.uploadAudioBtn);
        ImageButton playAudioButton = findViewById(R.id.playAudioBtn);
        audioSeekBar = findViewById(R.id.audioSeekBar);
        imagePreview = findViewById(R.id.imagePreview);

        //ids
        EditText noteTitle = findViewById(R.id.noteTitle);
        EditText noteContent = findViewById(R.id.noteContent);
        Button saveBtn = findViewById(R.id.saveBtn);
        Button cancelBtn = findViewById(R.id.cancelBtn);


        mediaPlayer = new MediaPlayer();


        selectImage = registerForActivityResult(
                new ActivityResultContracts.OpenDocument(), uri -> {
                    if (uri != null) {
                        getContentResolver().takePersistableUriPermission(
                                uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        userImage = uri;
                        imagePreview.setImageURI(uri);
                    }
                });

        selectAudio = registerForActivityResult(
                new ActivityResultContracts.OpenDocument(), uri -> {
                    if (uri != null) {
                        getContentResolver().takePersistableUriPermission(
                                uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        userAudio = uri;
                    }
                });

        playAudioButton.setOnClickListener(v -> {

            if (userAudio == null) {
                return;
            }

            /// First time audio is played
            if (mediaPlayer != null && !alreadyPlaying()) {

                mediaPlayer = MediaPlayer.create(
                        CreateNoteActivity.this,
                        userAudio
                );
                audioSeekBar.setMax(
                        mediaPlayer.getDuration()
                );

                mediaPlayer.setOnCompletionListener(mp -> {

                    playAudioButton.setImageResource(
                            android.R.drawable.ic_media_play
                    );

                    audioSeekBar.setProgress(0);
                    mediaPlayer.seekTo(0);
                });
                alreadyPlaying = true;
            }

            ///On button press pause or play audio, and change button image
            if (mediaPlayer.isPlaying()) {

                mediaPlayer.pause();
                /// Change icon to PLAY
                playAudioButton.setImageResource(
                        android.R.drawable.ic_media_play
                );
            } else {
                mediaPlayer.start();
                /// Change icon to PAUSE
                playAudioButton.setImageResource(
                        android.R.drawable.ic_media_pause
                );

                updateSeekBar();
            }
        });

        audioSeekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {
                        if (fromUser &&
                                mediaPlayer != null) {

                            mediaPlayer.seekTo(progress);
                        }
                    }
                    @Override
                    public void onStartTrackingTouch(
                            SeekBar seekBar) {
                    }
                    @Override
                    public void onStopTrackingTouch(
                            SeekBar seekBar) {
                    }
                });

        uploadImageButton.setOnClickListener(v ->
                selectImage.launch(new String[]{"image/*"}));
        uploadAudioButton.setOnClickListener(v ->
                selectAudio.launch(new String[]{"audio/*"}));
        //save button and cancel button functionality
        NoteStorageHelper storageSystem = new NoteStorageHelper(this);
        storageSystem.loadList();

        //save
        saveBtn.setOnClickListener(v -> {
            String title = noteTitle.getText().toString();
            String content = noteContent.getText().toString();
            if (title.isEmpty()){
                noteTitle.setError("Please enter a title or note");
                return;
            }
            //imageUri
            String imageUriStr = "";
            if (userImage != null){imageUriStr = userImage.toString();}
            //audioUri
            String audioUriStr = "";
            if (userAudio != null){audioUriStr = userAudio.toString();}

            //creating and saving Note with helper
            Note savedNote = new Note(title, content, imageUriStr, audioUriStr);
            storageSystem.addNote(savedNote);
            //finish activity
            finish();
        });
        //cancel
        cancelBtn.setOnClickListener(v -> {
            finish();
        });

        Button startBrowseCreateNote = findViewById(R.id.startBrowseCreateNote);
        Button stopBrowseCreateNote = findViewById(R.id.stopBrowseCreateNote);
        startBrowseCreateNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startService(new Intent(CreateNoteActivity.this, MusicService.class));
            }
        });
        stopBrowseCreateNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopService(new Intent(CreateNoteActivity.this, MusicService.class));
            }
        });







    }


    public boolean alreadyPlaying() {
        return alreadyPlaying;
    }

    private void updateSeekBar() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (mediaPlayer != null &&
                        mediaPlayer.isPlaying()) {
                    audioSeekBar.setProgress(
                            mediaPlayer.getCurrentPosition());
                    handler.postDelayed(this, 500);
                }
            }
        }, 0);
    }
    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

}


