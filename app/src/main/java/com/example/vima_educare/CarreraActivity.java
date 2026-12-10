package com.example.vima_educare;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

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

        ViewCompat.setOnApplyWindowInsetsListener(
                vistaPrincipal,
                (vista, insets) -> {

                    Insets barras = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    vista.setPadding(
                            barras.left,
                            barras.top,
                            barras.right,
                            barras.bottom
                    );

                    return insets;
                }
        );

        inicializarControles();

        if (savedInstanceState != null) {

            presentacionExpandida = savedInstanceState.getBoolean(
                    "presentacion_expandida",
                    false
            );
        }

        actualizarPresentacion();

        configurarPresentacion();
        configurarAccesos();
        configurarNavegacion();
    }

    private void inicializarControles() {

        textoPresentacion = findViewById(
                R.id.texto_presentacion_ampliada
        );

        textoBotonPresentacion = findViewById(
                R.id.texto_boton_presentacion
        );

        iconoPresentacion = findViewById(
                R.id.icono_presentacion
        );

        desplazamientoCarrera = findViewById(
                R.id.desplazamiento_carrera
        );
    }

    private void configurarPresentacion() {

        View botonPresentacion = findViewById(
                R.id.boton_leer_presentacion
        );

        botonPresentacion.setOnClickListener(v -> {

            presentacionExpandida = !presentacionExpandida;

            actualizarPresentacion();

        });
    }

    private void actualizarPresentacion() {

        if (presentacionExpandida) {

            textoPresentacion.setVisibility(View.VISIBLE);

            textoBotonPresentacion.setText(
                    R.string.vima_carrera_ocultar_presentacion
            );

            iconoPresentacion.setRotation(-90f);

        } else {

            textoPresentacion.setVisibility(View.GONE);

            textoBotonPresentacion.setText(
                    R.string.vima_carrera_leer_presentacion
            );

            iconoPresentacion.setRotation(0f);
        }
    }

    private void configurarAccesos() {

        configurarMensaje(
                R.id.tarjeta_perfil_profesional,
                R.string.vima_mensaje_perfil_pendiente
        );

        configurarMensaje(
                R.id.tarjeta_plan_estudios,
                R.string.vima_mensaje_plan_pendiente
        );

        configurarMensaje(
                R.id.tarjeta_modulos_formativos,
                R.string.vima_mensaje_modulos_pendiente
        );
    }

    private void configurarNavegacion() {

        View botonInicio = findViewById(R.id.nav_inicio);

        botonInicio.setOnClickListener(v -> finish());

        View botonCarrera = findViewById(R.id.nav_carrera);

        botonCarrera.setOnClickListener(v ->
                desplazamientoCarrera.smoothScrollTo(0, 0)
        );

        configurarMensaje(
                R.id.nav_aprende,
                R.string.vima_mensaje_aprende_pendiente
        );

        configurarMensaje(
                R.id.nav_practica,
                R.string.vima_mensaje_practica_pendiente
        );
    }

    private void configurarMensaje(int id, int mensajeId) {

        View boton = findViewById(id);

        if (boton != null) {

            boton.setOnClickListener(v ->

                    Toast.makeText(
                            this,
                            mensajeId,
                            Toast.LENGTH_SHORT
                    ).show()

            );
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle estado) {

        estado.putBoolean(
                "presentacion_expandida",
                presentacionExpandida
        );

        super.onSaveInstanceState(estado);
    }
}