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

public class App_Multiscreen2 extends AppCompatActivity {

    Button b11;
    EditText app7nom, app7prenom, app7email;

    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_app_multiscreen2);


        b11 = findViewById(R.id.act7Dem);
        app7nom = findViewById(R.id.app7nom);
        app7prenom = findViewById(R.id.app7prenom);
        app7email = findViewById(R.id.app7email);



        b11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent ii = new Intent(App_Multiscreen2.this, app7_main2.class);
                ii.putExtra("nom7", app7nom.getText().toString());
                ii.putExtra("prenom7", app7prenom.getText().toString());
                ii.putExtra("email7", app7email.getText().toString());
                startActivity(ii);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}