package com.example.vima_educare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class CuestionariosSignosActivity extends AppCompatActivity {
    private final Leccion[] lecciones = DatosLecciones.obtenerSignosVitales();
    private final int[] iconos = {
            R.drawable.ic_vocacion_servicio, R.drawable.ic_practica,
            R.drawable.ic_vocacion_servicio, R.drawable.ic_estetoscopio,
            R.drawable.ic_estetoscopio, R.drawable.ic_practica
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_cuestionarios_signos);

        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        configurarListado();
        configurarNavegacion();
    }

    private void configurarListado() {
        ListView listado = findViewById(R.id.listado_cuestionarios_signos);
        View cabecera = getLayoutInflater().inflate(R.layout.cabecera_cuestionarios_signos, listado, false);
        View pie = getLayoutInflater().inflate(R.layout.pie_signos_vitales, listado, false);
        listado.addHeaderView(cabecera, null, false);
        listado.addFooterView(pie, null, false);
        cabecera.findViewById(R.id.boton_regresar_temas).setOnClickListener(v -> finish());
        listado.setAdapter(new AdaptadorCuestionarios());
        listado.setOnItemClickListener((padre, vista, posicion, id) -> {
            int indice = posicion - listado.getHeaderViewsCount();
            if (indice >= 0 && indice < lecciones.length) {
                abrirCuestionario(lecciones[indice]);
            }
        });
    }

    private void abrirCuestionario(Leccion leccion) {
        // En el siguiente bloque se enviará el identificador leccion.id al motor.
        Toast.makeText(this, getString(R.string.vima_cue_pendiente,
                getString(leccion.titulo)), Toast.LENGTH_SHORT).show();
    }

    private class AdaptadorCuestionarios extends ArrayAdapter<Leccion> {
        AdaptadorCuestionarios() {
            super(CuestionariosSignosActivity.this, R.layout.item_cuestionario, lecciones);
        }

        @Override
        public View getView(int posicion, View vista, ViewGroup padre) {
            if (vista == null) {
                vista = getLayoutInflater().inflate(R.layout.item_cuestionario, padre, false);
            }
            Leccion leccion = getItem(posicion);
            ImageView icono = vista.findViewById(R.id.icono_cuestionario);
            TextView numero = vista.findViewById(R.id.texto_numero_cuestionario);
            TextView nombre = vista.findViewById(R.id.texto_nombre_cuestionario);
            icono.setImageResource(iconos[posicion]);
            numero.setText(getString(R.string.vima_cue_numero, posicion + 1));
            nombre.setText(leccion.titulo);
            return vista;
        }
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
