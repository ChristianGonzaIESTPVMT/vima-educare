package com.example.vima_educare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class CuestionariosTemasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_cuestionarios_temas);

        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        findViewById(R.id.boton_regresar_practica).setOnClickListener(v -> finish());
        findViewById(R.id.tarjeta_cuestionario_signos).setOnClickListener(v -> {
            Intent intencion = new Intent(this, CuestionariosSignosActivity.class);
            startActivity(intencion);
        });
        findViewById(R.id.tarjeta_cuestionario_instrumental).setOnClickListener(v -> abrirCuestionarioInstrumental());
        configurarNavegacion();
    }

    private void abrirCuestionarioInstrumental() {
        // Acceso provisional hasta implementar el motor de cuestionarios.
        Toast.makeText(this, getString(R.string.vima_cue_pendiente,
                getString(R.string.vima_cui_instrumental_titulo)), Toast.LENGTH_SHORT).show();
    }

    private void configurarNavegacion() {
        findViewById(R.id.nav_inicio).setOnClickListener(v -> abrirPantalla(MainActivity.class));
        findViewById(R.id.nav_carrera).setOnClickListener(v -> abrirPantalla(CarreraActivity.class));
        findViewById(R.id.nav_aprende).setOnClickListener(v -> abrirPantalla(AprendeActivity.class));
        findViewById(R.id.nav_practica).setOnClickListener(v -> abrirPantalla(PracticaActivity.class));
    }

    private void abrirPantalla(Class<?> destino) {
        Intent intencion = new Intent(this, destino);
        intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intencion);
        finish();
    }
}
