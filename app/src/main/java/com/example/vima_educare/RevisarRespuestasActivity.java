package com.example.vima_educare;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class RevisarRespuestasActivity extends AppCompatActivity {
    private ResultadoEvaluacion resultado;
    private int posicion;
    private final String[] letras = {"A", "B", "C", "D"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_revisar_respuestas);
        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });
        long id = getIntent().getLongExtra(ResultadoEvaluacion.EXTRA_ID, -1);
        resultado = ResultadoEvaluacion.cargar(this, id);
        if (resultado == null) {
            Toast.makeText(this, R.string.vima_res_invalido, Toast.LENGTH_LONG).show();
            finish();
            return;
        }
        if (savedInstanceState != null) posicion = savedInstanceState.getInt("posicion", 0);
        if (posicion < 0 || posicion >= resultado.total) posicion = 0;
        ((TextView) findViewById(R.id.nombre_revision)).setText(resultado.nombre);
        configurarEventos();
        mostrarPregunta();
    }

    private void configurarEventos() {
        findViewById(R.id.boton_regresar_revision).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        findViewById(R.id.boton_anterior_revision).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (posicion > 0) {
                    posicion--;
                    mostrarPregunta();
                }
            }
        });
        findViewById(R.id.boton_siguiente_revision).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (posicion == resultado.total - 1) {
                    finish();
                } else {
                    posicion++;
                    mostrarPregunta();
                }
            }
        });
    }

    private void mostrarPregunta() {
        Pregunta pregunta = resultado.preguntas[posicion];
        String elegida = resultado.elegidas[posicion];
        String correcta = resultado.correctas[posicion];
        boolean acierto = elegida.equals(correcta);
        ((TextView) findViewById(R.id.avance_revision)).setText(
                getString(R.string.vima_eval_avance, posicion + 1, resultado.total));
        ((TextView) findViewById(R.id.porcentaje_revision)).setText(
                getString(R.string.vima_eval_porcentaje, (posicion + 1) * 100 / resultado.total));
        LinearLayout barra = findViewById(R.id.barra_revision);
        barra.getChildAt(0).setLayoutParams(new LinearLayout.LayoutParams(0, -1, posicion + 1));
        barra.getChildAt(1).setLayoutParams(new LinearLayout.LayoutParams(0, -1, resultado.total - posicion - 1));
        TextView estado = findViewById(R.id.estado_revision);
        estado.setText(acierto ? R.string.vima_eval_correcta : R.string.vima_eval_incorrecta);
        estado.setTextColor(ContextCompat.getColor(this, acierto ? R.color.vima_carrera_icono : R.color.vima_res_rojo));
        ((TextView) findViewById(R.id.enunciado_revision)).setText(pregunta.enunciado);
        TextView[] opciones = {findViewById(R.id.revision_a), findViewById(R.id.revision_b),
                findViewById(R.id.revision_c), findViewById(R.id.revision_d)};
        for (int i = 0; i < opciones.length; i++) {
            String texto = getString(R.string.vima_eval_alternativa, letras[i], getString(pregunta.alternativas[i]));
            boolean seleccionada = letras[i].equals(elegida);
            boolean esCorrecta = letras[i].equals(correcta);
            if (seleccionada && esCorrecta) texto += "\n" + getString(R.string.vima_res_tu_correcta);
            else if (seleccionada) texto += "\n" + getString(R.string.vima_res_tu_respuesta);
            else if (esCorrecta) texto += "\n" + getString(R.string.vima_res_clave);
            opciones[i].setText(texto);
            opciones[i].setBackgroundResource(esCorrecta ? R.drawable.bg_tarjeta_carrera :
                    seleccionada ? R.drawable.bg_resultado_error : R.drawable.bg_tarjeta_instituto);
            opciones[i].setTextColor(ContextCompat.getColor(this, esCorrecta ? R.color.vima_carrera_icono :
                    seleccionada ? R.color.vima_res_rojo : R.color.vima_texto_principal));
        }
        TextView explicacion = findViewById(R.id.explicacion_revision);
        if (correcta.equals(letras[pregunta.correcta])) {
            explicacion.setText(pregunta.explicacion);
        } else {
            // Evitar presentar una explicación actual como si fuera la de una clave anterior.
            explicacion.setText(R.string.vima_res_clave_actualizada);
        }
        findViewById(R.id.boton_anterior_revision).setEnabled(posicion > 0);
        ((Button) findViewById(R.id.boton_siguiente_revision)).setText(posicion == resultado.total - 1
                ? R.string.vima_res_volver_resultados : R.string.vima_res_siguiente);
        ((ScrollView) findViewById(R.id.desplazamiento_revision)).scrollTo(0, 0);
    }

    @Override
    protected void onSaveInstanceState(Bundle estado) {
        super.onSaveInstanceState(estado);
        estado.putInt("posicion", posicion);
    }
}
