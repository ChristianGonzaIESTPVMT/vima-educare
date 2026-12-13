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

public class PerfilProfesionalActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_perfil_profesional);

        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        configurarNavegacion();
    }

    private void configurarNavegacion() {
        findViewById(R.id.boton_regresar_carrera).setOnClickListener(v -> finish());
        findViewById(R.id.nav_carrera).setOnClickListener(v -> finish());
        findViewById(R.id.nav_inicio).setOnClickListener(v -> {
            Intent intencion = new Intent(this, MainActivity.class);
            intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intencion);
            finish();
        });
        findViewById(R.id.nav_aprende).setOnClickListener(v -> {
            Intent intencion = new Intent(this, AprendeActivity.class);
            intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intencion);
        });
        findViewById(R.id.nav_practica).setOnClickListener(v -> {
            Intent intencion = new Intent(this, PracticaActivity.class);
            intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intencion);
        });
        findViewById(R.id.tarjeta_plan_desde_perfil).setOnClickListener(v -> {
            Intent intencion = new Intent(this, PlanEstudiosActivity.class);
            startActivity(intencion);
        });
    }

    private void configurarMensaje(int id, int mensajeId) {
        findViewById(id).setOnClickListener(v ->
                Toast.makeText(this, mensajeId, Toast.LENGTH_SHORT).show());
    }
}
