package com.example.vima_educare;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class CuestionarioActivity extends AppCompatActivity {
    public static final String EXTRA_CUESTIONARIO = "id_cuestionario";
    public static final String ID_GENERAL = "general";
    public static final String EXTRA_ORIGEN = "origen_cuestionario";
    public static final String ORIGEN_LECCION = "leccion";
    public static final String ORIGEN_INSTRUMENTAL = "instrumental";
    private final String[] letras = {"A", "B", "C", "D"};
    private Pregunta[] preguntas;
    private int[] respuestas;
    private int posicion, aciertos, seleccion = -1;
    private boolean confirmada, finalizado, guardado;
    private boolean general;
    private long idEvaluacion = -1;
    private String nombre;
    private RadioGroup grupo;
    private RadioButton[] opciones;
    private Button boton;
    private View retroalimentacion;
    private DatabaseHelper baseDatos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_cuestionario);
        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        if (!cargarCuestionario(savedInstanceState)) {
            Toast.makeText(this, R.string.vima_eval_invalido, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        inicializarControles();
        baseDatos = new DatabaseHelper(this);
        prepararRespuestas();
        recuperarEstado(savedInstanceState);
        configurarEventos();
        mostrarPregunta();
        if (finalizado) mostrarResultado();
    }

    // Seleccionar las preguntas y configurar la cabecera según el tipo de evaluación.
    private boolean cargarCuestionario(Bundle estado) {
        String id = getIntent().getStringExtra(EXTRA_CUESTIONARIO);
        general = ID_GENERAL.equals(id);
        Leccion leccion = DatosLecciones.buscarLeccion(id);
        boolean instrumental = "instrumental".equals(id);
        if (general) {
            if (estado == null) {
                preguntas = DatosPreguntas.obtenerEvaluacionGeneral();
            } else {
                preguntas = DatosPreguntas.recuperarPreguntas(estado.getStringArray("orden_preguntas"));
            }
        } else {
            preguntas = DatosPreguntas.obtenerPreguntas(id);
        }
        if (preguntas.length == 0 || (!general && !instrumental && leccion == null)) {
            return false;
        }
        if (general) {
            nombre = getString(R.string.vima_gen_titulo);
            ((TextView) findViewById(R.id.etiqueta_cuestionario)).setText(R.string.vima_gen_etiqueta_preguntas);
            ((TextView) findViewById(R.id.subtitulo_cuestionario)).setText(R.string.vima_gen_subtitulo);
            ((TextView) findViewById(R.id.boton_regresar_cuestionario)).setText(R.string.vima_gen_salir);
            findViewById(R.id.foto_cuestionario).setVisibility(View.GONE);
            findViewById(R.id.banner_cuestionario).setBackgroundResource(R.drawable.bg_tarjeta_carrera);
        } else {
            nombre = getString(instrumental ? R.string.vima_cui_instrumental_titulo : leccion.titulo);
            ((TextView) findViewById(R.id.subtitulo_cuestionario)).setText(instrumental
                    ? R.string.vima_eval_subtitulo : R.string.vima_eval_subtitulo_signos);
            ((ImageView) findViewById(R.id.foto_cuestionario)).setImageResource(instrumental
                    ? R.drawable.instrumental_medico_portada : R.drawable.signos_vitales_portada);
            if (!instrumental) {
                findViewById(R.id.banner_cuestionario).setBackgroundResource(R.drawable.bg_tarjeta_carrera);
            }
        }
        ((TextView) findViewById(R.id.titulo_cuestionario)).setText(nombre);
        return true;
    }

    private void inicializarControles() {
        grupo = findViewById(R.id.grupo_alternativas);
        opciones = new RadioButton[]{findViewById(R.id.alternativa_a), findViewById(R.id.alternativa_b),
                findViewById(R.id.alternativa_c), findViewById(R.id.alternativa_d)};
        boton = findViewById(R.id.boton_comprobar);
        retroalimentacion = findViewById(R.id.tarjeta_retroalimentacion);
    }

    private void prepararRespuestas() {
        respuestas = new int[preguntas.length];
        for (int i = 0; i < respuestas.length; i++) {
            respuestas[i] = -1;
        }
    }

    // Conservar el avance de un intento cuando Android recrea la pantalla.
    private void recuperarEstado(Bundle estado) {
        if (estado == null) return;
        int[] anteriores = estado.getIntArray("respuestas");
        if (anteriores == null || anteriores.length != preguntas.length) return;
        respuestas = anteriores;
        posicion = estado.getInt("posicion");
        aciertos = estado.getInt("aciertos");
        seleccion = estado.getInt("seleccion", -1);
        confirmada = estado.getBoolean("confirmada");
        finalizado = estado.getBoolean("finalizado");
        guardado = estado.getBoolean("guardado");
        idEvaluacion = estado.getLong("id_evaluacion", -1);
    }

    private void configurarEventos() {
        grupo.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int checkedId) {
                if (!confirmada && !finalizado) {
                    seleccion = -1;
                    for (int i = 0; i < opciones.length; i++) {
                        if (opciones[i].getId() == checkedId) seleccion = i;
                    }
                    boton.setEnabled(seleccion != -1);
                }
            }
        });
        boton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (finalizado) return;
                if (confirmada) avanzar();
                else comprobarRespuesta();
            }
        });
        findViewById(R.id.boton_regresar_cuestionario).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                solicitarSalida();
            }
        });
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                solicitarSalida();
            }
        });
    }

    private void mostrarPregunta() {
        Pregunta pregunta = preguntas[posicion];
        int seleccionAnterior = seleccion;
        int porcentaje = (posicion + 1) * 100 / preguntas.length;
        ((TextView) findViewById(R.id.avance_cuestionario)).setText(
                getString(R.string.vima_eval_avance, posicion + 1, preguntas.length));
        ((TextView) findViewById(R.id.porcentaje_cuestionario)).setText(
                getString(R.string.vima_eval_porcentaje, porcentaje));
        ((TextView) findViewById(R.id.numero_pregunta)).setText(
                getString(R.string.vima_eval_numero, posicion + 1));
        ((TextView) findViewById(R.id.enunciado_pregunta)).setText(pregunta.enunciado);
        actualizarBarra();

        grupo.clearCheck();
        for (int i = 0; i < opciones.length; i++) {
            opciones[i].setText(getString(R.string.vima_eval_alternativa,
                    letras[i], getString(pregunta.alternativas[i])));
            opciones[i].setEnabled(!confirmada && !finalizado);
            opciones[i].setBackgroundResource(R.drawable.bg_tarjeta_instituto);
            opciones[i].setTextColor(ContextCompat.getColor(this, R.color.vima_texto_principal));
        }
        seleccion = seleccionAnterior;
        if (seleccion != -1) grupo.check(opciones[seleccion].getId());
        retroalimentacion.setVisibility(View.GONE);
        boton.setText(general ? R.string.vima_gen_confirmar : R.string.vima_eval_comprobar);
        boton.setEnabled(seleccion != -1 && !finalizado);
        if (confirmada) mostrarRetroalimentacion();
        if (finalizado) boton.setEnabled(false);
        ScrollView scroll = findViewById(R.id.desplazamiento_cuestionario);
        scroll.smoothScrollTo(0, 0);
    }

    private void actualizarBarra() {
        LinearLayout segmentos = findViewById(R.id.segmentos_cuestionario);
        for (int i = 0; i < segmentos.getChildCount(); i++) {
            View segmento = segmentos.getChildAt(i);
            segmento.setVisibility(i < preguntas.length ? View.VISIBLE : View.GONE);
            segmento.setBackgroundColor(ContextCompat.getColor(this,
                    i <= posicion ? R.color.vima_turquesa : R.color.vima_borde));
        }
    }

    private void comprobarRespuesta() {
        if (seleccion == -1 || confirmada || finalizado) return;
        respuestas[posicion] = seleccion;
        if (seleccion == preguntas[posicion].correcta) aciertos++;
        confirmada = true;
        mostrarRetroalimentacion();
    }

    private void mostrarRetroalimentacion() {
        for (RadioButton opcion : opciones) opcion.setEnabled(false);
        if (general) {
            mostrarConfirmacionGeneral();
        } else {
            mostrarCorreccionTematica();
        }
        retroalimentacion.setVisibility(View.VISIBLE);
        boton.setEnabled(!finalizado);
        if (posicion == preguntas.length - 1) {
            boton.setText(general ? R.string.vima_gen_finalizar : R.string.vima_eval_finalizar);
        } else {
            boton.setText(R.string.vima_eval_siguiente);
        }
    }

    // Evaluación general: no revelar la respuesta correcta durante el intento.
    private void mostrarConfirmacionGeneral() {
        retroalimentacion.setBackgroundResource(R.drawable.bg_tarjeta_aprende);
        TextView titulo = findViewById(R.id.titulo_retroalimentacion);
        titulo.setText(R.string.vima_gen_registrada);
        titulo.setTextColor(ContextCompat.getColor(this, R.color.vima_aprende_icono));
        findViewById(R.id.clave_pregunta).setVisibility(View.GONE);
        ((TextView) findViewById(R.id.explicacion_pregunta)).setText(R.string.vima_gen_continuar);
    }

    // Cuestionario temático: mostrar la clave y su explicación.
    private void mostrarCorreccionTematica() {
        Pregunta pregunta = preguntas[posicion];
        boolean correcta = respuestas[posicion] == pregunta.correcta;
        opciones[pregunta.correcta].setBackgroundResource(R.drawable.bg_tarjeta_carrera);
        if (!correcta && respuestas[posicion] >= 0) {
            opciones[respuestas[posicion]].setBackgroundResource(R.drawable.bg_tarjeta_mi_aprendizaje);
        }
        retroalimentacion.setBackgroundResource(correcta ? R.drawable.bg_tarjeta_carrera
                : R.drawable.bg_tarjeta_mi_aprendizaje);
        TextView titulo = findViewById(R.id.titulo_retroalimentacion);
        titulo.setText(correcta ? R.string.vima_eval_correcta : R.string.vima_eval_incorrecta);
        titulo.setTextColor(ContextCompat.getColor(this, correcta ? R.color.vima_carrera_icono : R.color.vima_texto_principal));
        TextView clave = findViewById(R.id.clave_pregunta);
        clave.setVisibility(View.VISIBLE);
        clave.setText(getString(R.string.vima_eval_clave,
                letras[pregunta.correcta], getString(pregunta.alternativas[pregunta.correcta])));
        ((TextView) findViewById(R.id.explicacion_pregunta)).setText(pregunta.explicacion);
    }

    private void avanzar() {
        if (!confirmada || finalizado) return;
        if (posicion == preguntas.length - 1) {
            finalizarCuestionario();
            return;
        }
        posicion++;
        confirmada = false;
        seleccion = -1;
        mostrarPregunta();
    }

    private void finalizarCuestionario() {
        if (finalizado) return;
        for (int respuesta : respuestas) {
            if (respuesta < 0) return;
        }
        finalizado = true;
        boton.setEnabled(false);
        idEvaluacion = guardarEvaluacion();
        guardado = idEvaluacion > 0;
        mostrarResultado();
    }

    // Guardar el intento y sus respuestas en una única transacción SQLite.
    private long guardarEvaluacion() {
        try {
            SQLiteDatabase db = baseDatos.getWritableDatabase();
            db.beginTransaction();
            try {
                long id = baseDatos.insertarEvaluacion(nombre, general ? "general" : "tematico", preguntas.length, aciertos);
                if (id == -1) return -1;
                for (int i = 0; i < preguntas.length; i++) {
                    boolean insertada = baseDatos.insertarRespuesta(id, preguntas[i].id,
                            letras[respuestas[i]], letras[preguntas[i].correcta]);
                    if (!insertada) return -1;
                }
                db.setTransactionSuccessful();
                return id;
            } finally {
                db.endTransaction();
            }
        } catch (SQLiteException error) {
            return -1;
        }
    }

    private void mostrarResultado() {
        if (guardado && idEvaluacion > 0) {
            Intent intencion = new Intent(this, ResultadosActivity.class);
            intencion.putExtra(ResultadoEvaluacion.EXTRA_ID, idEvaluacion);
            intencion.putExtra(EXTRA_ORIGEN, getIntent().getStringExtra(EXTRA_ORIGEN));
            intencion.putExtra(ResultadosActivity.EXTRA_DESDE_HISTORIAL,
                    getIntent().getBooleanExtra(ResultadosActivity.EXTRA_DESDE_HISTORIAL, false));
            startActivity(intencion);
            finish();
            return;
        }
        String resumen = getString(R.string.vima_eval_resumen, aciertos, preguntas.length,
                preguntas.length - aciertos, aciertos * 100 / preguntas.length);
        resumen += "\n\n" + getString(R.string.vima_eval_error_guardar);
        new AlertDialog.Builder(this)
                .setTitle(general ? R.string.vima_gen_resultado : R.string.vima_eval_resultado)
                .setMessage(resumen)
                .setCancelable(false)
                .setPositiveButton(R.string.vima_eval_volver, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogo, int cual) {
                        finish();
                    }
                })
                .setNegativeButton(R.string.vima_eval_reintentar, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogo, int cual) {
                        reiniciar();
                    }
                })
                .show();
    }

    private void reiniciar() {
        posicion = 0;
        aciertos = 0;
        seleccion = -1;
        confirmada = false;
        finalizado = false;
        guardado = false;
        idEvaluacion = -1;
        if (general) preguntas = DatosPreguntas.obtenerEvaluacionGeneral();
        prepararRespuestas();
        mostrarPregunta();
    }

    private void solicitarSalida() {
        if (finalizado) { finish(); return; }
        new AlertDialog.Builder(this)
                .setTitle(general ? R.string.vima_gen_abandonar : R.string.vima_eval_salir_titulo)
                .setMessage(R.string.vima_eval_salir_mensaje)
                .setPositiveButton(R.string.vima_eval_salir, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogo, int cual) {
                        finish();
                    }
                })
                .setNegativeButton(R.string.vima_eval_continuar, null)
                .show();
    }

    @Override
    protected void onSaveInstanceState(Bundle estado) {
        super.onSaveInstanceState(estado);
        if (preguntas == null || respuestas == null) return;
        if (general) {
            String[] orden = new String[preguntas.length];
            for (int i = 0; i < preguntas.length; i++) orden[i] = preguntas[i].id;
            estado.putStringArray("orden_preguntas", orden);
        }
        estado.putIntArray("respuestas", respuestas);
        estado.putInt("posicion", posicion);
        estado.putInt("aciertos", aciertos);
        estado.putInt("seleccion", seleccion);
        estado.putBoolean("confirmada", confirmada);
        estado.putBoolean("finalizado", finalizado);
        estado.putBoolean("guardado", guardado);
        estado.putLong("id_evaluacion", idEvaluacion);
    }

    @Override
    protected void onDestroy() {
        if (baseDatos != null) baseDatos.close();
        super.onDestroy();
    }
}
