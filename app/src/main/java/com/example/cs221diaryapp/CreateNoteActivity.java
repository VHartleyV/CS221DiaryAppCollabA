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
        Button cancelButton = findViewById(R.id.cancelBtn);
        audioSeekBar = findViewById(R.id.audioSeekBar);
        imagePreview = findViewById(R.id.imagePreview);

		//ids
		EditText noteTitle = findViewById(R.id.noteTitle);
        EditText noteContent = findViewById(R.id.noteContent);
        Button saveBtn = findViewById(R.id.saveBtn);
        Button cancelBtn = findViewById(R.id.cancelBtn);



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
            if (mediaPlayer != null){
                mediaPlayer.release();
            }
			

            mediaPlayer = MediaPlayer.create(CreateNoteActivity.this, userAudio
            );

            mediaPlayer.start();

            audioSeekBar.setMax(
                    mediaPlayer.getDuration()
            );

            updateSeekBar();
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
                selectImage.launch("*/*"));
        uploadAudioButton.setOnClickListener(v ->
                selectAudio.launch("*/*"));

        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent backToMainPage = new Intent(
                        CreateNoteActivity.this, MainActivity.class);
                startActivity(backToMainPage);
            }
        });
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


