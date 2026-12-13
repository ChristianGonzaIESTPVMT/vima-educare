package com.example.vima_educare;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class LeccionActivity extends AppCompatActivity {
    public static final String EXTRA_LECCION = "id_leccion";
    private final Leccion[] lecciones = DatosLecciones.obtenerSignosVitales();
    private Leccion leccion;
    private int indice;
    private DatabaseHelper baseDatos;
    private Button botonFinalizar;
    private TextView textoEstado;
    private boolean guardando;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_leccion);
        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });
        leccion = DatosLecciones.buscarLeccion(getIntent().getStringExtra(EXTRA_LECCION));
        if (leccion == null) {
            Toast.makeText(this, R.string.vima_lec_invalida, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        for (int i = 0; i < lecciones.length; i++) {
            if (lecciones[i].id.equals(leccion.id)) { indice = i; break; }
        }
        baseDatos = new DatabaseHelper(this);
        botonFinalizar = findViewById(R.id.boton_finalizar_leccion);
        textoEstado = findViewById(R.id.texto_estado_contenido);
        mostrarContenido();
        findViewById(R.id.boton_regresar_signos).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        findViewById(R.id.boton_cuestionario).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                abrirCuestionario();
            }
        });
        botonFinalizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finalizarLeccion();
            }
        });
        actualizarEstado();
    }

    private void mostrarContenido() {
        ((TextView) findViewById(R.id.texto_posicion_leccion)).setText(
                getString(R.string.vima_lec_posicion, indice + 1, lecciones.length));
        ((TextView) findViewById(R.id.texto_etiqueta_leccion)).setText(
                getString(R.string.vima_lec_etiqueta, indice + 1));
        ((TextView) findViewById(R.id.texto_titulo_contenido)).setText(leccion.titulo);
        ((ImageView) findViewById(R.id.foto_contenido_leccion)).setImageResource(leccion.foto);
        ((TextView) findViewById(R.id.texto_objetivo_leccion)).setText(leccion.objetivo);
        ((TextView) findViewById(R.id.texto_fuentes_leccion)).setText(leccion.fuentes);
        LinearLayout segmentos = findViewById(R.id.segmentos_leccion);
        for (int i = 0; i < segmentos.getChildCount(); i++) {
            segmentos.getChildAt(i).setBackgroundColor(ContextCompat.getColor(this,
                    i == indice ? R.color.vima_turquesa : R.color.vima_borde));
        }
        LinearLayout contenedor = findViewById(R.id.contenedor_secciones);
        int numero = 1;
        for (String[] seccion : leccion.secciones) {
            View tarjeta = getLayoutInflater().inflate(R.layout.item_seccion_leccion, contenedor, false);
            TextView titulo = tarjeta.findViewById(R.id.texto_seccion_titulo);
            LinearLayout contenido = tarjeta.findViewById(R.id.contenedor_seccion);
            boolean recordar = seccion[0].equals("Para recordar");
            titulo.setText(recordar ? seccion[0] : String.format(java.util.Locale.getDefault(), "%02d. %s", numero++, seccion[0]));
            if (recordar || seccion[0].equals("Señales de alerta")) {
                contenido.setBackgroundResource(R.drawable.bg_tarjeta_mi_aprendizaje);
            } else if (seccion[0].equals("Caso educativo")) {
                contenido.setBackgroundResource(R.drawable.bg_tarjeta_aprende);
            }
            for (String parrafo : seccion[1].split("\n")) {
                int separador = parrafo.indexOf('|');
                if (separador >= 0) {
                    mostrarDato(contenido, parrafo.substring(0, separador),
                            parrafo.substring(separador + 1));
                } else {
                    mostrarParrafo(contenido, parrafo);
                }
            }
            contenedor.addView(tarjeta);
        }
    }

    private void mostrarDato(LinearLayout contenido, String nombre, String valor) {
        View bloque = getLayoutInflater().inflate(R.layout.item_dato_leccion, contenido, false);
        TextView textoNombre = bloque.findViewById(R.id.texto_nombre_dato_leccion);
        TextView textoValor = bloque.findViewById(R.id.texto_valor_dato_leccion);
        textoNombre.setText(nombre);
        textoValor.setText(valor);
        contenido.addView(bloque);
    }

    private void mostrarParrafo(LinearLayout contenido, String parrafo) {
        TextView texto = (TextView) getLayoutInflater().inflate(
                R.layout.item_parrafo_leccion, contenido, false);
        texto.setText(parrafo);
        contenido.addView(texto);
    }

    private boolean estaCompletada(String id) {
        Cursor cursor = baseDatos.consultarLeccion(id);
        try { return cursor.moveToFirst(); }
        finally { cursor.close(); }
    }

    private void actualizarEstado() {
        try {
            boolean completa = estaCompletada(leccion.id);
            textoEstado.setText(completa ? R.string.vima_lec_completa : R.string.vima_lec_pendiente);
            textoEstado.setTextColor(ContextCompat.getColor(this,
                    completa ? R.color.vima_carrera_icono : R.color.vima_texto_secundario));
            botonFinalizar.setText(completa ? R.string.vima_lec_ya_completa : R.string.vima_lec_finalizar);
        } catch (SQLiteException error) {
            textoEstado.setText(R.string.vima_sig_estado_desconocido);
        }
    }

    private int contarCompletadas() {
        int total = 0;
        for (Leccion elemento : lecciones) if (estaCompletada(elemento.id)) total++;
        return total;
    }

    private void finalizarLeccion() {
        if (guardando) return;
        guardando = true;
        botonFinalizar.setEnabled(false);
        try {
            // El botón es la única acción que registra progreso.
            // Consultar antes de insertar permite volver a leer sin sumar duplicados.
            if (!estaCompletada(leccion.id)) baseDatos.insertarProgreso(leccion.id);
            if (!estaCompletada(leccion.id)) {
                Toast.makeText(this, R.string.vima_lec_error, Toast.LENGTH_LONG).show();
                return;
            }
            actualizarEstado();
            if (indice == lecciones.length - 1) {
                Toast.makeText(this, R.string.vima_lec_confirmacion, Toast.LENGTH_SHORT).show();
                finish();
                return;
            }
            int total = contarCompletadas();
            int porcentaje = Math.round(total * 100f / lecciones.length);
            Leccion siguiente = lecciones[indice + 1];
            new AlertDialog.Builder(this)
                    .setTitle(R.string.vima_lec_confirmacion)
                    .setMessage(getString(R.string.vima_lec_confirmacion_texto,
                            getString(leccion.titulo), total, lecciones.length, porcentaje))
                    .setPositiveButton(getString(R.string.vima_lec_siguiente, getString(siguiente.titulo)),
                            new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialogo, int opcion) {
                                    Intent intencion = new Intent(LeccionActivity.this, LeccionActivity.class);
                                    intencion.putExtra(EXTRA_LECCION, siguiente.id);
                                    startActivity(intencion);
                                    finish();
                                }
                            })
                    .setNegativeButton(R.string.vima_lec_volver, new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogo, int opcion) {
                            finish();
                        }
                    })
                    .show();
        } catch (SQLiteException error) {
            Toast.makeText(this, R.string.vima_lec_error, Toast.LENGTH_LONG).show();
        } finally {
            guardando = false;
            botonFinalizar.setEnabled(true);
        }
    }

    private void abrirCuestionario() {
        // El cuestionario no modifica el progreso de lectura.
        Intent intencion = new Intent(this, CuestionarioActivity.class);
        intencion.putExtra(CuestionarioActivity.EXTRA_CUESTIONARIO, leccion.id);
        intencion.putExtra(CuestionarioActivity.EXTRA_ORIGEN, CuestionarioActivity.ORIGEN_LECCION);
        startActivity(intencion);
    }

    @Override
    protected void onDestroy() {
        if (baseDatos != null) baseDatos.close();
        super.onDestroy();
    }
}
