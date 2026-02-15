package com.example.appiagi2_26;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class atelier8_Toast extends AppCompatActivity {
    Button b18, b28, b38, b48, b58;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        b18 = findViewById(R.id.b18);
        b28 = findViewById(R.id.b28);
        b38 = findViewById(R.id.b38);
        b48 = findViewById(R.id.b48);
        b58 = findViewById(R.id.b58);


        // Toast courte durée
        b18.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "Toast léger", Toast.LENGTH_SHORT).show();
            }
        });

        // Toast longue durée
        b28.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "Toast duré", Toast.LENGTH_LONG).show();
            }
        });

        // Dialogue avec un seul bouton
        b38.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder boite1 = new AlertDialog.Builder(atelier8_Toast.this);
                boite1.setTitle("Boite de dialogue 1");
                boite1.setMessage("Message de la boite");
                boite1.setPositiveButton("OK", null);
                boite1.show();
            }
        });

        // Dialogue avec deux boutons
        b48.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder boite2 = new AlertDialog.Builder(atelier8_Toast.this);
                boite2.setTitle("Boite de dialogue 2");
                boite2.setMessage("Voulez-vous continuer ?");
                boite2.setPositiveButton("Oui", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(atelier8_Toast.this, "Action Oui", Toast.LENGTH_SHORT).show();
                    }
                });
                boite2.setNegativeButton("Non", null);
                boite2.show();
            }
        });

        // Dialogue avec zone de saisie (EditText)
        b58.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder boite3 = new AlertDialog.Builder(atelier8_Toast.this);
                boite3.setTitle("Boite de dialogue 3");

                final EditText input1 = new EditText(atelier8_Toast.this);
                boite3.setView(input1); // Ajout de la zone de saisie

                boite3.setPositiveButton("Valider", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        String texte = input1.getText().toString();
                        Toast.makeText(atelier8_Toast.this, "Saisi : " + texte, Toast.LENGTH_SHORT).show();
                    }
                });
                boite3.setNeutralButton("Annuler", null);
                boite3.setNegativeButton("Quitter", null);
                boite3.show();
            }
        });

        setContentView(R.layout.activity_atelier8_toast);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}