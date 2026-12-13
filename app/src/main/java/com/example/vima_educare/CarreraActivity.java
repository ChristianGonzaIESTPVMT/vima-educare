package com.example.vima_educare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class CarreraActivity extends AppCompatActivity {

    private TextView textoPresentacion;
    private TextView textoBotonPresentacion;
    private ImageView iconoPresentacion;
    private ScrollView desplazamientoCarrera;
    private boolean presentacionExpandida = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_carrera);

        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        inicializarControles();
        if (savedInstanceState != null) {
            presentacionExpandida = savedInstanceState.getBoolean("presentacion_expandida", false);
        }
        actualizarPresentacion();
        configurarPresentacion();
        configurarAccesos();
        configurarNavegacion();
    }

    private void inicializarControles() {
        textoPresentacion = findViewById(R.id.texto_presentacion_ampliada);
        textoBotonPresentacion = findViewById(R.id.texto_boton_presentacion);
        iconoPresentacion = findViewById(R.id.icono_presentacion);
        desplazamientoCarrera = findViewById(R.id.desplazamiento_carrera);
    }

    private void configurarPresentacion() {
        findViewById(R.id.boton_leer_presentacion).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                presentacionExpandida = !presentacionExpandida;
                actualizarPresentacion();
            }
        });
    }

    private void actualizarPresentacion() {
        if (presentacionExpandida) {
            textoPresentacion.setVisibility(View.VISIBLE);
            textoBotonPresentacion.setText(R.string.vima_carrera_ocultar_presentacion);
            iconoPresentacion.setRotation(-90f);
        } else {
            textoPresentacion.setVisibility(View.GONE);
            textoBotonPresentacion.setText(R.string.vima_carrera_leer_presentacion);
            iconoPresentacion.setRotation(0f);
        }
    }

    private void configurarAccesos() {
        findViewById(R.id.tarjeta_perfil_profesional).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(CarreraActivity.this, PerfilProfesionalActivity.class);
                startActivity(intencion);
            }
        });
        findViewById(R.id.tarjeta_plan_estudios).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(CarreraActivity.this, PlanEstudiosActivity.class);
                startActivity(intencion);
            }
        });
    }

    private void configurarNavegacion() {
        findViewById(R.id.nav_inicio).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(CarreraActivity.this, MainActivity.class);
                intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intencion);
                finish();
            }
        });
        findViewById(R.id.nav_carrera).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                desplazamientoCarrera.smoothScrollTo(0, 0);
            }
        });
        findViewById(R.id.nav_aprende).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(CarreraActivity.this, AprendeActivity.class);
                intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intencion);
            }
        });
        findViewById(R.id.nav_practica).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(CarreraActivity.this, PracticaActivity.class);
                intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intencion);
            }
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle estado) {
        estado.putBoolean("presentacion_expandida", presentacionExpandida);
        super.onSaveInstanceState(estado);
    }
}
