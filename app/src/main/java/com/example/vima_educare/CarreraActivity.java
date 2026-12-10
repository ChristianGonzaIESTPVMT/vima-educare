package com.example.vima_educare;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class CarreraActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_carrera);

        View vistaPrincipal = findViewById(R.id.main);

        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            vista.setPadding(
                    barras.left,
                    barras.top,
                    barras.right,
                    barras.bottom
            );

            return insets;
        });

        configurarNavegacion();
    }

    private void configurarNavegacion() {
        View botonInicio = findViewById(R.id.nav_inicio);
        View botonCarrera = findViewById(R.id.nav_carrera);
        View botonAprende = findViewById(R.id.nav_aprende);
        View botonPractica = findViewById(R.id.nav_practica);

        if (botonInicio != null) {
            botonInicio.setOnClickListener(v -> finish());
        }

        if (botonCarrera != null) {
            botonCarrera.setOnClickListener(v ->
                    Toast.makeText(
                            this,
                            R.string.vima_carrera_titulo,
                            Toast.LENGTH_SHORT
                    ).show()
            );
        }

        if (botonAprende != null) {
            botonAprende.setOnClickListener(v ->
                    Toast.makeText(
                            this,
                            R.string.vima_mensaje_aprende_pendiente,
                            Toast.LENGTH_SHORT
                    ).show()
            );
        }

        if (botonPractica != null) {
            botonPractica.setOnClickListener(v ->
                    Toast.makeText(
                            this,
                            R.string.vima_mensaje_practica_pendiente,
                            Toast.LENGTH_SHORT
                    ).show()
            );
        }
    }
}