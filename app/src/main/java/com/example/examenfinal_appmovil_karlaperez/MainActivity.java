package com.example.examenfinal_appmovil_karlaperez;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Encontrar los botones por su ID
        Button btnInfo = findViewById(R.id.btn_info);
        Button btnVisitas = findViewById(R.id.btn_visitas);

        // Cuando el usuario haga clic en "Información"
        btnInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Ir a la pantalla de información
                Intent intent = new Intent(MainActivity.this, InfoActivity.class);
                startActivity(intent);
            }
        });

        // Cuando el usuario haga clic en "Mis Visitas"
        btnVisitas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Ir a la pantalla de visitas
                Intent intent = new Intent(MainActivity.this, VisitasActivity.class);
                startActivity(intent);
            }
        });
    }
}