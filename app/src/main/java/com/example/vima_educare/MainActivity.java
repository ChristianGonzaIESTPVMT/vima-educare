package com.example.vima_educare;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class    MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_inicio);

        View vistaPrincipal = findViewById(R.id.main);

        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {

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
        });

        inicializarBaseDatos();

        configurarBotones();
    }

    // INICIALIZAR BASE DE DATOS
    private void inicializarBaseDatos() {

        DatabaseHelper administrador = new DatabaseHelper(this);

        administrador.getWritableDatabase();

        administrador.close();
    }

    // CONFIGURAR BOTONES DE INICIO
    private void configurarBotones() {

        // TARJETAS PRINCIPALES
        configurarBoton(
                R.id.tarjeta_carrera,
                R.string.vima_carrera_titulo
        );

        configurarBoton(
                R.id.tarjeta_aprende,
                R.string.vima_aprende_titulo
        );

        configurarBoton(
                R.id.tarjeta_practica,
                R.string.vima_practica_titulo
        );

        configurarBoton(
                R.id.tarjeta_mi_aprendizaje,
                R.string.vima_progreso_titulo
        );

        // TARJETA INSTITUCIONAL
        configurarBoton(
                R.id.tarjeta_instituto,
                R.string.vima_instituto_titulo
        );

        // BARRA DE NAVEGACION
        configurarBoton(
                R.id.nav_inicio,
                R.string.vima_nav_inicio
        );

        configurarBoton(
                R.id.nav_carrera,
                R.string.vima_nav_carrera
        );

        configurarBoton(
                R.id.nav_aprende,
                R.string.vima_nav_aprende
        );

        configurarBoton(
                R.id.nav_practica,
                R.string.vima_nav_practica
        );
    }

    // CONFIGURAR ACCIONES DE LOS BOTONES
    private void configurarBoton(int id, int mensajeId) {

        View boton = findViewById(id);

        if (boton != null) {

            boton.setOnClickListener(v -> {

                Toast.makeText(
                        this,
                        mensajeId,
                        Toast.LENGTH_SHORT
                ).show();

            });
        }
    }
}
