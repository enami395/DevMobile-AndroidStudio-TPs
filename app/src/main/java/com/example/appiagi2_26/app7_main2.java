package com.example.appiagi2_26;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class app7_main2 extends AppCompatActivity {
    Button relation;
    TextView app7aff;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_app7_main2);

        Intent intent=getIntent();

        app7aff = findViewById(R.id.app7aff);
        String nom = intent.getStringExtra("nom7");
        String prenom = intent.getStringExtra("prenom7");
        String email = intent.getStringExtra("email7");
        relation = findViewById(R.id.relation);
        app7aff.setText("Bonjour "+prenom +" "+nom+" "+" dont l'email est "+email);
        relation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(app7_main2.this, App_Multiscreen2.class);
                startActivity(i);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}