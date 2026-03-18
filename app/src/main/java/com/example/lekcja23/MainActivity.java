package com.example.lekcja23;

import androidx.appcompat.app.AppCompatActivity;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;

public class MainActivity extends AppCompatActivity {

    private MediaPlayer mainPlayer;
    private MediaPlayer animalPlayer;
    private VideoView videoView;
    private CheckBox cbLoop;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        Button btnPlay = findViewById(R.id.btnPlay);
        Button btnPause = findViewById(R.id.btnPause);
        Button btnStop = findViewById(R.id.btnStop);
        cbLoop = findViewById(R.id.cbLoop);
        ImageView imgCat = findViewById(R.id.imgCat);
        ImageView imgDog = findViewById(R.id.imgDog);
        videoView = findViewById(R.id.videoView);

        // Inicjalizacja głównego odtwarzacza (Zadanie 1)
        initMainPlayer();

        // --- ZADANIE 1, 2, 5: PANEL AUDIO ---
        btnPlay.setOnClickListener(v -> {
            if (mainPlayer != null) {
                // Zadanie 2: Ustawienie pętli przed startem
                mainPlayer.setLooping(cbLoop.isChecked());
                mainPlayer.start();
            }
        });

        btnPause.setOnClickListener(v -> {
            if (mainPlayer != null && mainPlayer.isPlaying()) {
                mainPlayer.pause();
            }
        });

        btnStop.setOnClickListener(v -> {
            if (mainPlayer != null) {
                mainPlayer.stop();
                initMainPlayer(); // Ponowne przygotowanie obiektu (Zadanie 1)
            }
        });

        // --- ZADANIE 3: ODGŁOSY ZWIERZĄT ---
        imgCat.setOnClickListener(v -> playAnimalSound(R.raw.cat_meow));
        imgDog.setOnClickListener(v -> playAnimalSound(R.raw.dog_bark));

        // --- ZADANIE 4: WIDEO Z AUTOSTARTEM ---
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.sample_video;
        videoView.setVideoURI(Uri.parse(videoPath));

        MediaController mc = new MediaController(this);
        videoView.setMediaController(mc);
        mc.setAnchorView(videoView);

        videoView.start(); // Autostart (Zadanie 4)
    }

    // Metoda pomocnicza do inicjalizacji głównego playera (Zadanie 1 & 5)
    private void initMainPlayer() {
        if (mainPlayer != null) mainPlayer.release();

        mainPlayer = MediaPlayer.create(this, R.raw.main_music);

        // Zadanie 5: Informacja o zakończeniu
        mainPlayer.setOnCompletionListener(mp -> {
            if (!mp.isLooping()) {
                Toast.makeText(this, "Odtwarzanie zakończone", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Metoda do odtwarzania krótkich efektów zwierząt (Zadanie 3)
    private void playAnimalSound(int resourceId) {
        if (animalPlayer != null) animalPlayer.release();
        animalPlayer = MediaPlayer.create(this, resourceId);
        animalPlayer.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mainPlayer != null) {
            mainPlayer.release();
            mainPlayer = null;
        }
        if (animalPlayer != null) {
            animalPlayer.release();
            animalPlayer = null;
        }
    }
}