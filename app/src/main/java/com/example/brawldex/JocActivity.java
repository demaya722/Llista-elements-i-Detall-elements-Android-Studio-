
package com.example.brawldex;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class JocActivity extends AppCompatActivity {

    Button btnTornar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_joc);

        btnTornar = findViewById(R.id.btnTornar);

        // Tornar a la pantalla principal
        btnTornar.setOnClickListener(v -> {
            finish();
        });
    }
}
