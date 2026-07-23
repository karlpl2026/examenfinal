package com.example.examenfinal_appmovil_karlaperez;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class VisitasActivity extends AppCompatActivity {

    // Variables para los elementos de la pantalla
    private ListView listViewVisitas;
    private EditText etDescripcion;
    private Button btnAgregar;

    // Lista para guardar las visitas
    private ArrayList<String> listaDeVisitas;
    private ArrayAdapter<String> adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_visitas);

        // Configurar la barra de herramientas
        Toolbar toolbar = findViewById(R.id.toolbar_visitas);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Conectar las variables con los elementos del XML
        listViewVisitas = findViewById(R.id.lv_visitas);
        etDescripcion = findViewById(R.id.et_descripcion);
        btnAgregar = findViewById(R.id.btn_agregar);

        // Inicializar la lista con datos de ejemplo
        listaDeVisitas = new ArrayList<>();
        listaDeVisitas.add("2026-07-20 - Visita educativa con estudiantes");
        listaDeVisitas.add("2026-07-18 - Recorrido guiado por las instalaciones");

        // Crear el adaptador para mostrar la lista
        adaptador = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1, // Diseño simple de Android
                listaDeVisitas
        );
        listViewVisitas.setAdapter(adaptador);

        // Configurar el botón "Agregar"
        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                agregarVisita();
            }
        });
    }

    // Método para agregar una visita
    private void agregarVisita() {
        // Obtener el texto del EditText
        String descripcion = etDescripcion.getText().toString().trim();

        // Validar que no esté vacío
        if (descripcion.isEmpty()) {
            Toast.makeText(this, "Por favor, escribe un comentario", Toast.LENGTH_SHORT).show();
            return;
        }

        // Obtener la fecha actual
        String fechaActual = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

        // Crear el texto de la visita
        String visitaCompleta = fechaActual + " - " + descripcion;

        // Agregar a la lista
        listaDeVisitas.add(visitaCompleta);

        // Notificar al adaptador que la lista cambió
        adaptador.notifyDataSetChanged();

        // Limpiar el campo de texto
        etDescripcion.setText("");

        // Mostrar mensaje de éxito
        Toast.makeText(this, "✅ Visita agregada con éxito", Toast.LENGTH_SHORT).show();
    }

    // Para la flecha de retroceso
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}