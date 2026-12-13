package com.example.vima_educare;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;

public class MisEvaluacionesActivity extends AppCompatActivity {
    private DatabaseHelper baseDatos;
    private boolean desdePractica;
    private final ArrayList<RegistroEvaluacion> registros = new ArrayList<>();
    private AdaptadorEvaluaciones adaptador;
    private View cabecera, estadoVacio, botonPractica;
    private TextView tituloEstado, detalleEstado, avisoOmitidos, orden;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_mis_evaluaciones);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });
        desdePractica = "practica".equals(getIntent().getStringExtra(MiAprendizajeActivity.EXTRA_ORIGEN));
        baseDatos = new DatabaseHelper(this);
        configurarListado();
        configurarNavegacion();
    }

    private void configurarListado() {
        ListView listado = findViewById(R.id.listado_mis_evaluaciones);
        cabecera = getLayoutInflater().inflate(R.layout.cabecera_mis_evaluaciones, listado, false);
        listado.addHeaderView(cabecera, null, false);
        listado.addFooterView(getLayoutInflater().inflate(R.layout.pie_signos_vitales, listado, false), null, false);
        cabecera.findViewById(R.id.boton_apr_regresar).setOnClickListener(v -> finish());
        estadoVacio = cabecera.findViewById(R.id.estado_mie_vacio);
        tituloEstado = cabecera.findViewById(R.id.titulo_mie_estado);
        detalleEstado = cabecera.findViewById(R.id.detalle_mie_estado);
        avisoOmitidos = cabecera.findViewById(R.id.aviso_mie_omitidos);
        orden = cabecera.findViewById(R.id.texto_mie_orden);
        botonPractica = cabecera.findViewById(R.id.boton_mie_practica);
        botonPractica.setOnClickListener(v -> abrirPantalla(PracticaActivity.class));
        adaptador = new AdaptadorEvaluaciones();
        listado.setAdapter(adaptador);
        listado.setOnItemClickListener((padre, vista, posicion, id) -> {
            int indice = posicion - listado.getHeaderViewsCount();
            if (indice >= 0 && indice < registros.size()) abrirResultado(registros.get(indice));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarHistorial();
    }

    private void cargarHistorial() {
        registros.clear();
        ArrayList<RegistroEvaluacion> candidatos = new ArrayList<>();
        int omitidos = 0;
        boolean error = false;
        try {
            Cursor cursor = baseDatos.consultarHistorial();
            try {
                while (cursor.moveToNext()) {
                    candidatos.add(new RegistroEvaluacion(
                            cursor.getLong(cursor.getColumnIndexOrThrow("id_evaluacion")),
                            cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                            cursor.getString(cursor.getColumnIndexOrThrow("tipo")),
                            cursor.getString(cursor.getColumnIndexOrThrow("fecha_hora")),
                            cursor.getInt(cursor.getColumnIndexOrThrow("total_preguntas")),
                            cursor.getInt(cursor.getColumnIndexOrThrow("correctas"))));
                }
            } finally {
                cursor.close();
            }
            // Reutilizar la validación del intento completo antes de mostrarlo.
            for (RegistroEvaluacion registro : candidatos) {
                ResultadoEvaluacion resultado = ResultadoEvaluacion.cargar(this, registro.id);
                if (resultado != null) {
                    registros.add(new RegistroEvaluacion(resultado.id, resultado.nombre,
                            resultado.tipo, registro.fecha, resultado.total, resultado.aciertos));
                } else {
                    omitidos++;
                }
            }
        } catch (SQLiteException errorConsulta) {
            registros.clear();
            error = true;
        }
        adaptador.notifyDataSetChanged();
        estadoVacio.setVisibility(registros.isEmpty() ? View.VISIBLE : View.GONE);
        orden.setVisibility(registros.isEmpty() ? View.GONE : View.VISIBLE);
        avisoOmitidos.setVisibility(!error && omitidos > 0 ? View.VISIBLE : View.GONE);
        if (error) {
            tituloEstado.setText(R.string.vima_mie_error);
            detalleEstado.setText(R.string.vima_mie_error_detalle);
            botonPractica.setVisibility(View.GONE);
        } else {
            tituloEstado.setText(omitidos > 0 ? R.string.vima_mie_sin_validas : R.string.vima_mie_vacio);
            detalleEstado.setText(omitidos > 0 ? R.string.vima_mie_omitidos : R.string.vima_mie_vacio_detalle);
            botonPractica.setVisibility(View.VISIBLE);
            if (registros.isEmpty()) avisoOmitidos.setVisibility(View.GONE);
        }
    }

    private void abrirResultado(RegistroEvaluacion registro) {
        Intent intencion = new Intent(this, ResultadosActivity.class);
        intencion.putExtra(ResultadoEvaluacion.EXTRA_ID, registro.id);
        intencion.putExtra(ResultadosActivity.EXTRA_DESDE_HISTORIAL, true);
        startActivity(intencion);
    }

    private class AdaptadorEvaluaciones extends ArrayAdapter<RegistroEvaluacion> {
        AdaptadorEvaluaciones() {
            super(MisEvaluacionesActivity.this, R.layout.item_evaluacion, registros);
        }

        @Override
        public View getView(int posicion, View vista, ViewGroup padre) {
            if (vista == null) vista = getLayoutInflater().inflate(R.layout.item_evaluacion, padre, false);
            RegistroEvaluacion registro = getItem(posicion);
            boolean general = registro.esGeneral();
            int color = ContextCompat.getColor(MisEvaluacionesActivity.this,
                    general ? R.color.vima_carrera_icono : R.color.vima_practica_icono);
            ImageView icono = vista.findViewById(R.id.icono_mie_tipo);
            icono.setImageResource(general ? R.drawable.ic_check_carrera : R.drawable.ic_practica);
            icono.setColorFilter(color);
            vista.findViewById(R.id.fondo_mie_icono).setBackgroundResource(
                    general ? R.drawable.bg_circulo_carrera : R.drawable.bg_circulo_practica);
            TextView tipo = vista.findViewById(R.id.texto_mie_tipo);
            tipo.setText(general ? R.string.vima_mie_tipo_general : R.string.vima_mie_tipo_tematico);
            tipo.setTextColor(color);
            ((TextView) vista.findViewById(R.id.texto_mie_nombre)).setText(registro.nombre);
            ((TextView) vista.findViewById(R.id.texto_mie_fecha)).setText(registro.obtenerFechaVisible());
            ((TextView) vista.findViewById(R.id.texto_mie_aciertos)).setText(
                    getString(R.string.vima_mia_cantidad, registro.aciertos, registro.total));
            ((TextView) vista.findViewById(R.id.texto_mie_porcentaje)).setText(
                    getString(R.string.vima_mia_porcentaje, registro.obtenerPorcentaje()));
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
