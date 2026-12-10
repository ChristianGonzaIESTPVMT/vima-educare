package com.example.vima_educare;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class SignosVitalesActivity extends AppCompatActivity {
    private final Leccion[] lecciones = DatosLecciones.obtenerSignosVitales();
    private final boolean[] completadas = new boolean[lecciones.length];
    private DatabaseHelper baseDatos;
    private AdaptadorLecciones adaptador;
    private TextView textoProgreso, textoPorcentaje;
    private ProgressBar barraProgreso;
    private boolean progresoDisponible;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_signos_vitales);
        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });
        baseDatos = new DatabaseHelper(this);
        configurarListado();
        configurarNavegacion();
    }

    private void configurarListado() {
        ListView listado = findViewById(R.id.listado_lecciones);
        View cabecera = getLayoutInflater().inflate(R.layout.cabecera_signos_vitales, listado, false);
        View pie = getLayoutInflater().inflate(R.layout.pie_signos_vitales, listado, false);
        listado.addHeaderView(cabecera, null, false);
        listado.addFooterView(pie, null, false);
        cabecera.findViewById(R.id.boton_regresar_cuidados).setOnClickListener(v -> finish());
        textoProgreso = cabecera.findViewById(R.id.texto_progreso_lecciones);
        textoPorcentaje = cabecera.findViewById(R.id.texto_porcentaje_lecciones);
        barraProgreso = cabecera.findViewById(R.id.barra_progreso_lecciones);
        barraProgreso.setMax(lecciones.length);
        adaptador = new AdaptadorLecciones();
        listado.setAdapter(adaptador);
        listado.setOnItemClickListener((padre, vista, posicion, id) -> {
            int indice = posicion - listado.getHeaderViewsCount();
            if (indice >= 0 && indice < lecciones.length) abrirLeccion(lecciones[indice]);
        });
    }

    private void abrirLeccion(Leccion leccion) {
        // Acceso provisional: en el siguiente bloque se enviará leccion.id mediante Intent.
        Toast.makeText(this, R.string.vima_sig_leccion_pendiente, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        actualizarProgreso();
    }

    private void actualizarProgreso() {
        int total = 0;
        try {
            // Consultar solo los seis identificadores válidos; nunca contar duplicados
            // ni registros ajenos a Signos vitales.
            for (int i = 0; i < lecciones.length; i++) {
                Cursor cursor = baseDatos.consultarLeccion(lecciones[i].id);
                try {
                    completadas[i] = cursor.moveToFirst();
                } finally {
                    cursor.close();
                }
                if (completadas[i]) total++;
            }
            progresoDisponible = true;
            textoProgreso.setText(getString(R.string.vima_sig_progreso_formato, total, lecciones.length));
            textoPorcentaje.setText(getString(R.string.vima_sig_porcentaje,
                    Math.round(total * 100f / lecciones.length)));
            barraProgreso.setVisibility(View.VISIBLE);
            barraProgreso.setProgress(total);
        } catch (SQLiteException error) {
            progresoDisponible = false;
            textoProgreso.setText(R.string.vima_sig_error_progreso);
            textoPorcentaje.setText("");
            barraProgreso.setVisibility(View.GONE);
        }
        adaptador.notifyDataSetChanged();
    }

    private class AdaptadorLecciones extends ArrayAdapter<Leccion> {
        AdaptadorLecciones() {
            super(SignosVitalesActivity.this, R.layout.item_leccion, lecciones);
        }

        @Override
        public View getView(int posicion, View vista, ViewGroup padre) {
            if (vista == null) vista = getLayoutInflater().inflate(R.layout.item_leccion, padre, false);
            Leccion leccion = getItem(posicion);
            ((ImageView) vista.findViewById(R.id.foto_leccion)).setImageResource(leccion.foto);
            ((TextView) vista.findViewById(R.id.texto_numero_leccion)).setText(
                    getString(R.string.vima_sig_numero, posicion + 1));
            ((TextView) vista.findViewById(R.id.texto_nombre_leccion)).setText(leccion.titulo);
            ((TextView) vista.findViewById(R.id.texto_descripcion_leccion)).setText(leccion.descripcion);
            TextView estado = vista.findViewById(R.id.texto_estado_leccion);
            ImageView icono = vista.findViewById(R.id.icono_estado_leccion);
            boolean completa = progresoDisponible && completadas[posicion];
            estado.setText(!progresoDisponible ? R.string.vima_sig_estado_desconocido
                    : completa ? R.string.vima_sig_completada : R.string.vima_sig_pendiente);
            int color = ContextCompat.getColor(SignosVitalesActivity.this,
                    completa ? R.color.vima_carrera_icono : R.color.vima_texto_secundario);
            estado.setTextColor(color);
            icono.setColorFilter(color);
            icono.setVisibility(completa ? View.VISIBLE : View.GONE);
            return vista;
        }
    }

    private void configurarNavegacion() {
        findViewById(R.id.nav_inicio).setOnClickListener(v -> abrirPantalla(MainActivity.class));
        findViewById(R.id.nav_carrera).setOnClickListener(v -> abrirPantalla(CarreraActivity.class));
        findViewById(R.id.nav_aprende).setOnClickListener(v -> abrirPantalla(AprendeActivity.class));
        findViewById(R.id.nav_practica).setOnClickListener(v -> Toast.makeText(this,
                R.string.vima_mensaje_practica_pendiente, Toast.LENGTH_SHORT).show());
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
