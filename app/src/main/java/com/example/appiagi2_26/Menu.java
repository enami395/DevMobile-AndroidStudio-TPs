package com.example.appiagi2_26;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Menu extends AppCompatActivity {
    Button atelier1, atelier2, atelier3, atelier4, atelier5;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);

        atelier1 = findViewById(R.id.atelier1);
        atelier2 = findViewById(R.id.atelier2);
        atelier3 = findViewById(R.id.atelier3);
        atelier4 = findViewById(R.id.atelier4);
        atelier5 = findViewById(R.id.atelier5);




        atelier1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent a1 = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(a1);
            }
        });

        atelier2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent a2 = new Intent(getApplicationContext(), App_Multiscreen2.class);
                startActivity(a2);
            }
        });

        atelier3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent a3 = new Intent(getApplicationContext(), atelier8_Toast.class);
                startActivity(a3);
            }
        });

        atelier4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent a4 = new Intent(getApplicationContext(), atelier11_img.class);
                startActivity(a4);
            }
        });

        atelier5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent a5 = new Intent(getApplicationContext(), atelier12_img.class);
                startActivity(a5);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}