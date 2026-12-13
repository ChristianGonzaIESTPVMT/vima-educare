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

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_inicio);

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

        inicializarBaseDatos();
        configurarBotones();
    }

    private void inicializarBaseDatos() {
        DatabaseHelper administrador = new DatabaseHelper(this);
        administrador.getWritableDatabase();
        administrador.close();
    }

    private void configurarBotones() {
        configurarBotonCarrera(R.id.tarjeta_carrera);
        configurarBotonCarrera(R.id.nav_carrera);

        findViewById(R.id.tarjeta_aprende).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(MainActivity.this, AprendeActivity.class);
                intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intencion);
            }
        });
        findViewById(R.id.tarjeta_practica).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(MainActivity.this, PracticaActivity.class);
                intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intencion);
            }
        });
        findViewById(R.id.tarjeta_mi_aprendizaje).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(MainActivity.this, MiAprendizajeActivity.class);
                intencion.putExtra(MiAprendizajeActivity.EXTRA_ORIGEN, "inicio");
                startActivity(intencion);
            }
        });

        findViewById(R.id.tarjeta_instituto).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(MainActivity.this, InstitutoActivity.class);
                startActivity(intencion);
            }
        });

        configurarBotonTexto(R.id.nav_inicio, R.string.vima_nav_inicio);
        findViewById(R.id.nav_aprende).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(MainActivity.this, AprendeActivity.class);
                intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intencion);
            }
        });
        findViewById(R.id.nav_practica).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(MainActivity.this, PracticaActivity.class);
                intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intencion);
            }
        });
    }

    private void configurarBotonCarrera(int id) {
        View boton = findViewById(id);

        if (boton != null) {
            boton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intencion = new Intent(MainActivity.this, CarreraActivity.class);
                    startActivity(intencion);
                }
            });
        }
    }

    private void configurarBotonTexto(int id, int mensajeId) {
        View boton = findViewById(id);

        if (boton != null) {
            boton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(
                            MainActivity.this,
                            mensajeId,
                            Toast.LENGTH_SHORT
                    ).show();
                }
            });
        }
    }
}
