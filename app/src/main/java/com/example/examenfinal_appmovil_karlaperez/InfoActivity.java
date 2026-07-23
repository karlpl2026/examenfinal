package com.example.examenfinal_appmovil_karlaperez;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class InfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info);

        // Configurar la barra de herramientas
        Toolbar toolbar = findViewById(R.id.toolbar_info);
        setSupportActionBar(toolbar);

        // Mostrar la flecha de retroceso
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    // Esto permite que la flecha de retroceso funcione
    @Override
    public boolean onSupportNavigateUp() {
        finish(); // Cierra esta pantalla y vuelve a la anterior
        return true;
    }
}