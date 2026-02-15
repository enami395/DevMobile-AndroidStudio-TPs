package com.example.appiagi2_26;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class activity_atelier2_act5 extends AppCompatActivity {

    EditText val1, val2;
    TextView  res;
    Button moins, plus, div, multi, clear;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_atelier2_act5);

        val1 = findViewById(R.id.val1);
        val2 = findViewById(R.id.val2);
        res = findViewById(R.id.res);

        plus = findViewById(R.id.plus);
        moins = findViewById(R.id.moins);
        multi = findViewById(R.id.multi);
        div = findViewById(R.id.div);
        clear = findViewById(R.id.clear);

        plus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // On récupère les valeurs AU MOMENT du clic
                //caster une chaine en entier(récupérer une chaine de caractère)
                int a = Integer.parseInt(val1.getText().toString());
                int b = Integer.parseInt(val2.getText().toString());
                res.setText(String.valueOf(a + b));
            }
        });
        moins.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int a = Integer.parseInt(val1.getText().toString());
                int b = Integer.parseInt(val2.getText().toString());
                res.setText(String.valueOf(a - b));
            }
        });
        multi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int a = Integer.parseInt(val1.getText().toString());
                int b = Integer.parseInt(val2.getText().toString());
                res.setText(String.valueOf(a * b));
            }
        });
        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                float a = Integer.parseInt(val1.getText().toString());
                float b = Integer.parseInt(val2.getText().toString());
                res.setText(String.format("%.2f", a / b));
            }
        });
        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                val1.setText("");
                val2.setText("");
                res.setText("");
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}