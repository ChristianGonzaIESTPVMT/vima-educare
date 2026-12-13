package com.example.vima_educare;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MiAprendizajeActivity extends AppCompatActivity {

    public static final String EXTRA_ORIGEN = "origen_aprendizaje";
    private final Leccion[] lecciones = DatosLecciones.obtenerSignosVitales();
    private final int[] segmentos = {R.id.segmento_apr_1, R.id.segmento_apr_2,
            R.id.segmento_apr_3, R.id.segmento_apr_4, R.id.segmento_apr_5,
            R.id.segmento_apr_6};
    private DatabaseHelper baseDatos;
    private boolean desdePractica;
    private TextView textoCantidad, textoPorcentaje, textoEstado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_mi_aprendizaje);

        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        desdePractica = "practica".equals(getIntent().getStringExtra(EXTRA_ORIGEN));
        baseDatos = new DatabaseHelper(this);
        textoCantidad = findViewById(R.id.texto_apr_cantidad);
        textoPorcentaje = findViewById(R.id.texto_apr_porcentaje);
        textoEstado = findViewById(R.id.texto_apr_estado);
        configurarAccesos();
        configurarNavegacion();
    }

    // Consultar progreso al entrar y al regresar a la pantalla.
    @Override
    protected void onResume() {
        super.onResume();
        actualizarProgreso();
    }

    private void actualizarProgreso() {
        int completadas = 0;
        try {
            for (Leccion leccion : lecciones) {
                Cursor cursor = baseDatos.consultarLeccion(leccion.id);
                try {
                    if (cursor.moveToFirst()) completadas++;
                } finally {
                    cursor.close();
                }
            }

            int total = lecciones.length;
            int porcentaje = Math.round(completadas * 100f / total);
            textoCantidad.setText(getString(R.string.vima_mia_cantidad, completadas, total));
            textoPorcentaje.setText(getString(R.string.vima_mia_porcentaje, porcentaje));
            textoEstado.setText(completadas == total ? getString(R.string.vima_mia_completo)
                    : getString(R.string.vima_mia_estado, completadas, total - completadas));
            findViewById(R.id.barra_apr_segmentos).setVisibility(View.VISIBLE);
            for (int i = 0; i < segmentos.length; i++) {
                findViewById(segmentos[i]).setBackgroundColor(ContextCompat.getColor(this,
                        i < completadas ? R.color.vima_turquesa : R.color.vima_borde));
            }
        } catch (SQLiteException error) {
            textoCantidad.setText(R.string.vima_mia_error);
            textoPorcentaje.setText("");
            textoEstado.setText(R.string.vima_mia_error_detalle);
            findViewById(R.id.barra_apr_segmentos).setVisibility(View.GONE);
        }
    }

    private void configurarAccesos() {
        ((TextView) findViewById(R.id.texto_apr_regresar)).setText(desdePractica
                ? R.string.vima_nav_practica : R.string.vima_nav_inicio);
        findViewById(R.id.boton_apr_regresar).setOnClickListener(v -> finish());
        findViewById(R.id.tarjeta_mis_lecciones).setOnClickListener(v -> {
            Intent intencion = new Intent(this, MisLeccionesActivity.class);
            intencion.putExtra(EXTRA_ORIGEN, desdePractica ? "practica" : "inicio");
            startActivity(intencion);
        });
        findViewById(R.id.tarjeta_mis_evaluaciones).setOnClickListener(v -> {
            Intent intencion = new Intent(this, MisEvaluacionesActivity.class);
            intencion.putExtra(EXTRA_ORIGEN, desdePractica ? "practica" : "inicio");
            startActivity(intencion);
        });
    }

    private void configurarNavegacion() {
        marcarNavegacion(R.id.nav_inicio, R.id.icono_apr_nav_inicio, R.id.texto_apr_nav_inicio, !desdePractica);
        marcarNavegacion(R.id.nav_practica, R.id.icono_apr_nav_practica, R.id.texto_apr_nav_practica, desdePractica);
        findViewById(R.id.nav_inicio).setOnClickListener(v -> abrirPantalla(MainActivity.class));
        findViewById(R.id.nav_carrera).setOnClickListener(v -> abrirPantalla(CarreraActivity.class));
        findViewById(R.id.nav_aprende).setOnClickListener(v -> abrirPantalla(AprendeActivity.class));
        findViewById(R.id.nav_practica).setOnClickListener(v -> abrirPantalla(PracticaActivity.class));
    }

    private void marcarNavegacion(int id, int iconoId, int textoId, boolean activo) {
        View boton = findViewById(id);
        boton.setBackgroundResource(activo ? R.drawable.bg_nav_seleccionado : 0);
        int color = ContextCompat.getColor(this, activo
                ? R.color.vima_nav_icono_activo : R.color.vima_nav_icono_inactivo);
        ((ImageView) findViewById(iconoId)).setColorFilter(color);
        ((TextView) findViewById(textoId)).setTextColor(color);
        ((TextView) findViewById(textoId)).setTypeface(null, activo ? Typeface.BOLD : Typeface.NORMAL);
    }

    private void abrirPantalla(Class<?> destino) {
        Intent intencion = new Intent(this, destino);
        intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intencion);
        finish();
    }

    @Override
    protected void onDestroy() {
        if (baseDatos != null) baseDatos.close();
        super.onDestroy();
    }
}
