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

public class CatalogoCompetenciasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_catalogo_competencias);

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
        configurarModulo(R.id.tarjeta_mp01, 0);
        configurarModulo(R.id.tarjeta_mp02, 1);
        configurarModulo(R.id.tarjeta_mp03, 2);
    }

    private void configurarModulo(int id, int modulo) {
        findViewById(id).setOnClickListener(v -> {
            Intent intencion = new Intent(this, ListadoCompetenciasActivity.class);
            intencion.putExtra(DatosCompetencias.EXTRA_MODULO, modulo);
            startActivity(intencion);
        });
    }

    private void configurarNavegacion() {
        findViewById(R.id.boton_regresar_aprende).setOnClickListener(v -> finish());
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

    private void configurarMensaje(int id, int mensajeId) {
        findViewById(id).setOnClickListener(v ->
                Toast.makeText(this, mensajeId, Toast.LENGTH_SHORT).show());
    }
}
