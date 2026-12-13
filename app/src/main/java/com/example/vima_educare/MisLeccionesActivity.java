package com.example.vima_educare;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MisLeccionesActivity extends AppCompatActivity {

    private final Leccion[] lecciones = DatosLecciones.obtenerSignosVitales();
    private final int[] segmentos = {R.id.segmento_apr_1, R.id.segmento_apr_2,
            R.id.segmento_apr_3, R.id.segmento_apr_4, R.id.segmento_apr_5,
            R.id.segmento_apr_6};
    private DatabaseHelper baseDatos;
    private boolean desdePractica;
    private final boolean[] completadasLecciones = new boolean[lecciones.length];
    private boolean progresoDisponible;
    private AdaptadorLecciones adaptador;
    private View cabecera;
    private TextView textoCantidad, textoPorcentaje, textoEstado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_mis_lecciones);

        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        desdePractica = "practica".equals(getIntent().getStringExtra(MiAprendizajeActivity.EXTRA_ORIGEN));
        baseDatos = new DatabaseHelper(this);
        configurarListado();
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
            for (int i = 0; i < lecciones.length; i++) {
                Cursor cursor = baseDatos.consultarLeccion(lecciones[i].id);
                try {
                    completadasLecciones[i] = cursor.moveToFirst();
                    if (completadasLecciones[i]) completadas++;
                } finally {
                    cursor.close();
                }
            }

            progresoDisponible = true;
            int total = lecciones.length;
            int porcentaje = Math.round(completadas * 100f / total);
            textoCantidad.setText(getString(R.string.vima_mia_cantidad, completadas, total));
            textoPorcentaje.setText(getString(R.string.vima_mia_porcentaje, porcentaje));
            textoEstado.setText(completadas == total ? getString(R.string.vima_mia_completo)
                    : getString(R.string.vima_mia_estado, completadas, total - completadas));
            cabecera.findViewById(R.id.barra_apr_segmentos).setVisibility(View.VISIBLE);
            for (int i = 0; i < segmentos.length; i++) {
                cabecera.findViewById(segmentos[i]).setBackgroundColor(ContextCompat.getColor(this,
                        i < completadas ? R.color.vima_turquesa : R.color.vima_borde));
            }
        } catch (SQLiteException error) {
            progresoDisponible = false;
            textoCantidad.setText(R.string.vima_mia_error);
            textoPorcentaje.setText("");
            textoEstado.setText(R.string.vima_mia_error_detalle);
            cabecera.findViewById(R.id.barra_apr_segmentos).setVisibility(View.GONE);
        }
        adaptador.notifyDataSetChanged();
    }

    private void configurarListado() {
        ListView listado = findViewById(R.id.listado_mis_lecciones);
        cabecera = getLayoutInflater().inflate(R.layout.cabecera_mis_lecciones, listado, false);
        listado.addHeaderView(cabecera, null, false);
        View pie = getLayoutInflater().inflate(R.layout.pie_signos_vitales, listado, false);
        listado.addFooterView(pie, null, false);
        cabecera.findViewById(R.id.boton_apr_regresar).setOnClickListener(v -> finish());
        textoCantidad = cabecera.findViewById(R.id.texto_apr_cantidad);
        textoPorcentaje = cabecera.findViewById(R.id.texto_apr_porcentaje);
        textoEstado = cabecera.findViewById(R.id.texto_apr_estado);
        adaptador = new AdaptadorLecciones();
        listado.setAdapter(adaptador);
        listado.setOnItemClickListener((padre, vista, posicion, id) -> {
            int indice = posicion - listado.getHeaderViewsCount();
            if (indice >= 0 && indice < lecciones.length) {
                Intent intencion = new Intent(this, LeccionActivity.class);
                intencion.putExtra(LeccionActivity.EXTRA_LECCION, lecciones[indice].id);
                startActivity(intencion);
            }
        });
    }

    private class AdaptadorLecciones extends ArrayAdapter<Leccion> {
        AdaptadorLecciones() {
            super(MisLeccionesActivity.this, R.layout.item_mi_leccion, lecciones);
        }

        @Override
        public View getView(int posicion, View vista, ViewGroup padre) {
            if (vista == null) vista = getLayoutInflater().inflate(R.layout.item_mi_leccion, padre, false);
            Leccion leccion = getItem(posicion);
            boolean completa = progresoDisponible && completadasLecciones[posicion];
            ImageView foto = vista.findViewById(R.id.foto_leccion);
            foto.setImageResource(completa ? R.drawable.ic_check_carrera : R.drawable.ic_aprende);
            foto.setColorFilter(ContextCompat.getColor(MisLeccionesActivity.this,
                    completa ? R.color.vima_carrera_icono : R.color.vima_aprende_icono));
            ((TextView) vista.findViewById(R.id.texto_numero_leccion)).setText(
                    getString(R.string.vima_sig_numero, posicion + 1));
            ((TextView) vista.findViewById(R.id.texto_nombre_leccion)).setText(leccion.titulo);
            TextView estado = vista.findViewById(R.id.texto_estado_leccion);
            estado.setText(!progresoDisponible ? R.string.vima_sig_estado_desconocido
                    : completa ? R.string.vima_sig_completada : R.string.vima_sig_pendiente);
            int color = ContextCompat.getColor(MisLeccionesActivity.this,
                    completa ? R.color.vima_carrera_icono : R.color.vima_texto_secundario);
            estado.setTextColor(color);
            ImageView icono = vista.findViewById(R.id.icono_estado_leccion);
            icono.setColorFilter(color);
            icono.setVisibility(completa ? View.VISIBLE : View.GONE);
            return vista;
        }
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
