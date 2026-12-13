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

public class AprendeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_aprende);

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
        findViewById(R.id.tarjeta_catalogo).setOnClickListener(v -> {
            Intent intencion = new Intent(this, CatalogoCompetenciasActivity.class);
            startActivity(intencion);
        });
        findViewById(R.id.tarjeta_cuidados).setOnClickListener(v -> {
            Intent intencion = new Intent(this, CuidadosBasicosActivity.class);
            startActivity(intencion);
        });
    }

    private void configurarNavegacion() {
        findViewById(R.id.nav_inicio).setOnClickListener(v -> abrirPantalla(MainActivity.class));
        findViewById(R.id.nav_carrera).setOnClickListener(v -> abrirPantalla(CarreraActivity.class));
        ScrollView desplazamiento = findViewById(R.id.desplazamiento_aprende);
        findViewById(R.id.nav_aprende).setOnClickListener(v -> desplazamiento.smoothScrollTo(0, 0));
        findViewById(R.id.nav_practica).setOnClickListener(v -> abrirPantalla(PracticaActivity.class));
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
