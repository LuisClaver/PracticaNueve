package com.example.practicanueve;

import androidx.appcompat.app.AppCompatActivity;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    private Button playSound1Button, playSound2Button;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        playSound1Button = findViewById(R.id.playSound1Button);
        playSound2Button = findViewById(R.id.playSound2Button);

        playSound1Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSound(R.raw.sound1);
            }
        });

        playSound2Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSound(R.raw.sound2);
            }
        });
    }

    private void playSound(int resourceId) {

        if (mediaPlayer!= null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }


        mediaPlayer = MediaPlayer.create(this, resourceId);


        mediaPlayer.start();


        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mp) {
                mp.release();
                mediaPlayer = null;
            }
        });
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer!= null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}