
package com.example.problem2nd;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.VideoView;
import android.app.AlertDialog;

public class MainActivity extends AppCompatActivity {

    VideoView videoView;
    Button btnFile, btnUrl, btnPlay, btnPause, btnStop, btnRestart;

    Uri mediaUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        videoView = findViewById(R.id.videoView);

        btnFile = findViewById(R.id.btnFile);
        btnUrl = findViewById(R.id.btnUrl);
        btnPlay = findViewById(R.id.btnPlay);
        btnPause = findViewById(R.id.btnPause);
        btnStop = findViewById(R.id.btnStop);
        btnRestart = findViewById(R.id.btnRestart);

        // Open File
        btnFile.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK,
                    MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, 1);
        });

        // Open URL
        btnUrl.setOnClickListener(v -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Enter Video URL");

            final EditText input = new EditText(this);
            builder.setView(input);

            builder.setPositiveButton("OK", (dialog, which) -> {
                String url = input.getText().toString();
                mediaUri = Uri.parse(url);
                videoView.setVideoURI(mediaUri);
            });

            builder.setNegativeButton("Cancel", null);
            builder.show();
        });

        // Play
        btnPlay.setOnClickListener(v -> videoView.start());

        // Pause
        btnPause.setOnClickListener(v -> videoView.pause());

        // Stop
        btnStop.setOnClickListener(v -> videoView.stopPlayback());

        // Restart
        btnRestart.setOnClickListener(v -> {
            videoView.seekTo(0);
            videoView.start();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(requestCode == 1 && resultCode == RESULT_OK) {
            mediaUri = data.getData();
            videoView.setVideoURI(mediaUri);
        }
    }
}