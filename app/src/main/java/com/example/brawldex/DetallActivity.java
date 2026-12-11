
package com.example.brawldex;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DetallActivity extends AppCompatActivity {

    private Button btnTornar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detall);

        // Relacionar el botó amb el XML
        btnTornar = findViewById(R.id.btnTornar);

        // Tornar a la pantalla principal
        btnTornar.setOnClickListener(v -> {
            finish();
        });
    }
}
