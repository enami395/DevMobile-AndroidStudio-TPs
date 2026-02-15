package com.example.appiagi2_26;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class atelier11_img extends AppCompatActivity {
    ImageView chat, chien;
    Button chiffre;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier11_img);

        chat = findViewById(R.id.chat);
        chien = findViewById(R.id.chien);
        chiffre = findViewById(R.id.chiffre);

        // Interaction Chat
        chat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "Coucou Chat", Toast.LENGTH_SHORT).show();
                MediaPlayer mpc = MediaPlayer.create(getApplicationContext(), R.raw.chat);
                mpc.start();
            }
        });

        // Interaction Chien
        chien.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "Coucou Chien", Toast.LENGTH_SHORT).show();
                MediaPlayer mpch = MediaPlayer.create(getApplicationContext(), R.raw.chien);
                mpch.start();
            }
        });

        chiffre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent ch = new Intent(getApplicationContext(), atelier11_img2.class);
                startActivity(ch);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}