package com.example.appiagi2_26;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class atelier12_img extends AppCompatActivity {
    ImageView an1, an2, an3, an4, an5, an6;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier12_img);

        an1 = findViewById(R.id.an1);
        an2 = findViewById(R.id.an2);
        an3 = findViewById(R.id.an3);
        an4 = findViewById(R.id.an4);
        an5 = findViewById(R.id.an5);
        an6 = findViewById(R.id.an6);

        an1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent an1 = new Intent(getApplicationContext(), atelier12_an1.class);
                startActivity(an1);
            }
        });

        an2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent an2 = new Intent(getApplicationContext(), atelier12_an2.class);
                startActivity(an2);
            }
        });

        an3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent an3 = new Intent(getApplicationContext(), atelier12_an3.class);
                startActivity(an3);
            }
        });

        an4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent an4 = new Intent(getApplicationContext(), atelier12_an4.class);
                startActivity(an4);
            }
        });

        an5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent an5 = new Intent(getApplicationContext(), atelier12_an5.class);
                startActivity(an5);
            }
        });

        an6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent an6 = new Intent(getApplicationContext(), atelier12_an6.class);
                startActivity(an6);
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}