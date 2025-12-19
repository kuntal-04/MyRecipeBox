package com.example.myrecipebox.activities;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myrecipebox.R;

public class VideoPlayerActivity extends AppCompatActivity {

    private static final String TAG = "VideoPlayerActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);

        VideoView videoView = findViewById(R.id.videoView);
        String videoName = getIntent().getStringExtra("videoName");

        Log.d(TAG, "Video name received: " + videoName);

        if (videoName == null) {
            Toast.makeText(this, "Video name is null!", Toast.LENGTH_SHORT).show();
            Log.e(TAG, "No video name received");
            return;
        }

        try {
            int videoResId = getResources().getIdentifier(videoName, "raw", getPackageName());
            Log.d(TAG, "Resolved videoResId: " + videoResId);

            if (videoResId == 0) {
                Toast.makeText(this, "Video not found in res/raw: " + videoName, Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Video not found: " + videoName);
                return;
            }

            Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + videoResId);
            Log.d(TAG, "Video URI: " + uri.toString());

            MediaController mediaController = new MediaController(this);
            videoView.setMediaController(mediaController);
            mediaController.setAnchorView(videoView);

            videoView.setVideoURI(uri);
            videoView.setOnErrorListener((mp, what, extra) -> {
                Toast.makeText(this, "Error while playing video", Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Video error: what=" + what + " extra=" + extra);
                return true;
            });

            videoView.start();

        } catch (Exception e) {
            Log.e(TAG, "Exception while playing video", e);
            Toast.makeText(this, "Exception: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
