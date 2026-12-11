
package com.example.brawldex;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Button;


import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;

public class MainActivity extends AppCompatActivity implements MyRVAdapter.OnItemClickListener {

    Brawler[] myDataSet;
    RecyclerView rvBrawlers;
    Button btnJugar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        omplirBrawlers();

        rvBrawlers = findViewById(R.id.rvBrawlers);
        btnJugar = findViewById(R.id.btnJugar);

        omplirDadesRV();

        // Obrir la pantalla del joc
        btnJugar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, JocActivity.class);
            startActivity(intent);
        });
    }

    // Configurar el RecyclerView
    private void omplirDadesRV() {

        rvBrawlers.setHasFixedSize(true);

        LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());

        rvBrawlers.setLayoutManager(layoutManager);

        MyRVAdapter mAdapter = new MyRVAdapter(MainActivity.this, myDataSet, this);

        rvBrawlers.setAdapter(mAdapter);
    }

    // Carregar les dades del JSON
    private void omplirBrawlers() {

        myDataSet = new Brawler[0];

        try {

            InputStream fitxer = getAssets().open("brawlers.json");

            byte[] dades = new byte[fitxer.available()];
            fitxer.read(dades);
            fitxer.close();

            String json = new String(dades, "UTF-8");

            JSONArray array = new JSONArray(json);

            myDataSet = new Brawler[array.length()];

            for (int i = 0; i < array.length(); i++) {

                JSONObject objecte = array.getJSONObject(i);

                int id = objecte.getInt("id");
                String nom = objecte.getString("nom");
                String raresa = objecte.getString("raresa");
                String classe = objecte.getString("classe");
                int vida = objecte.getInt("vida");
                String descripcio = objecte.getString("descripcio");
                String imatge = objecte.getString("imatge");
                String web = objecte.getString("web");
                boolean favorit = objecte.getBoolean("favorit");

                myDataSet[i] = new Brawler(
                        id, nom, raresa, classe, vida,
                        descripcio, imatge, web, favorit
                );
            }

        } catch (Exception e) {

            myDataSet = new Brawler[0];

            Toast.makeText(MainActivity.this,
                    "Error al carregar els Brawlers",
                    Toast.LENGTH_SHORT).show();
        }
    }

    // Obrir la pantalla de detalls
    @Override
    public void onItemClick(int position) {

        Intent intent = new Intent(MainActivity.this, DetallActivity.class);
        startActivity(intent);
    }
}
