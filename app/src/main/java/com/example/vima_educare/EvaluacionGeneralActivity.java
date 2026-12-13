package com.example.vima_educare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class EvaluacionGeneralActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_evaluacion_general);
        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });
        findViewById(R.id.boton_regresar_general).setOnClickListener(v -> finish());
        findViewById(R.id.boton_iniciar_general).setOnClickListener(v -> {
            Intent intencion = new Intent(this, CuestionarioActivity.class);
            intencion.putExtra(CuestionarioActivity.EXTRA_CUESTIONARIO, CuestionarioActivity.ID_GENERAL);
            startActivity(intencion);
        });
    }
}
