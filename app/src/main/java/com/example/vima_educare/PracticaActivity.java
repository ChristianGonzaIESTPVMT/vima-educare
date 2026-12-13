package com.example.vima_educare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class PracticaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_practica);

        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        configurarAccesos();
        configurarNavegacion();
    }

    private void configurarAccesos() {
        findViewById(R.id.tarjeta_cuestionarios).setOnClickListener(v -> {
            Intent intencion = new Intent(this, CuestionariosTemasActivity.class);
            startActivity(intencion);
        });
        findViewById(R.id.tarjeta_evaluacion_general).setOnClickListener(v -> {
            Intent intencion = new Intent(this, EvaluacionGeneralActivity.class);
            startActivity(intencion);
        });
        configurarMensaje(R.id.tarjeta_progreso_practica, R.string.vima_mensaje_progreso_pendiente);
    }

    private void configurarNavegacion() {
        findViewById(R.id.nav_inicio).setOnClickListener(v -> abrirPantalla(MainActivity.class));
        findViewById(R.id.nav_carrera).setOnClickListener(v -> abrirPantalla(CarreraActivity.class));
        findViewById(R.id.nav_aprende).setOnClickListener(v -> abrirPantalla(AprendeActivity.class));
        ScrollView desplazamiento = findViewById(R.id.desplazamiento_practica);
        findViewById(R.id.nav_practica).setOnClickListener(v -> desplazamiento.smoothScrollTo(0, 0));
    }

    private void abrirPantalla(Class<?> destino) {
        Intent intencion = new Intent(this, destino);
        intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intencion);
        finish();
    }

    private void configurarMensaje(int id, int mensajeId) {
        findViewById(id).setOnClickListener(v ->
                Toast.makeText(this, mensajeId, Toast.LENGTH_SHORT).show());
    }
}
