package com.example.vima_educare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultadosActivity extends AppCompatActivity {
    public static final String EXTRA_DESDE_HISTORIAL = "desde_historial";
    private ResultadoEvaluacion resultado;
    private boolean desdeHistorial;
    private String origen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_resultados);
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
        desdeHistorial = getIntent().getBooleanExtra(EXTRA_DESDE_HISTORIAL, false);
        origen = getIntent().getStringExtra(CuestionarioActivity.EXTRA_ORIGEN);
        mostrarResultado();
        configurarBotones();
    }

    private void mostrarResultado() {
        ((TextView) findViewById(R.id.nombre_resultado)).setText(resultado.nombre);
        ((TextView) findViewById(R.id.porcentaje_resultado)).setText(
                getString(R.string.vima_eval_porcentaje, resultado.aciertos * 100 / resultado.total));
        ((TextView) findViewById(R.id.aciertos_resultado)).setText(
                getString(R.string.vima_res_aciertos, resultado.aciertos, resultado.total));
        ((TextView) findViewById(R.id.correctas_resultado)).setText(String.valueOf(resultado.aciertos));
        ((TextView) findViewById(R.id.incorrectas_resultado)).setText(String.valueOf(resultado.total - resultado.aciertos));
        LinearLayout barra = findViewById(R.id.barra_resultado);
        View aciertos = barra.getChildAt(0), errores = barra.getChildAt(1);
        aciertos.setLayoutParams(new LinearLayout.LayoutParams(0, -1, resultado.aciertos));
        errores.setLayoutParams(new LinearLayout.LayoutParams(0, -1, resultado.total - resultado.aciertos));
    }

    private void configurarBotones() {
        findViewById(R.id.boton_revisar_respuestas).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(ResultadosActivity.this, RevisarRespuestasActivity.class);
                intencion.putExtra(ResultadoEvaluacion.EXTRA_ID, resultado.id);
                startActivity(intencion);
            }
        });
        findViewById(R.id.boton_reintentar_resultado).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(ResultadosActivity.this, CuestionarioActivity.class);
                intencion.putExtra(CuestionarioActivity.EXTRA_CUESTIONARIO, resultado.idCuestionario);
                intencion.putExtra(CuestionarioActivity.EXTRA_ORIGEN, origen);
                intencion.putExtra(EXTRA_DESDE_HISTORIAL, desdeHistorial);
                startActivity(intencion);
                finish();
            }
        });

        // La pantalla de origen permanece debajo del cuestionario y del resultado.
        TextView botonOrigen = findViewById(R.id.boton_volver_origen);
        if (!desdeHistorial && CuestionarioActivity.ORIGEN_LECCION.equals(origen)) {
            botonOrigen.setText(R.string.vima_res_volver_leccion);
            botonOrigen.setVisibility(View.VISIBLE);
        } else if (!desdeHistorial && CuestionarioActivity.ORIGEN_INSTRUMENTAL.equals(origen)) {
            botonOrigen.setText(R.string.vima_res_volver_instrumental);
            botonOrigen.setVisibility(View.VISIBLE);
        } else {
            botonOrigen.setVisibility(View.GONE);
        }
        botonOrigen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        TextView botonPractica = findViewById(R.id.boton_volver_practica);
        if (desdeHistorial) {
            botonPractica.setText(R.string.vima_mie_volver_historial);
        }
        botonPractica.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (desdeHistorial) {
                    finish();
                } else {
                    Intent intencion = new Intent(ResultadosActivity.this, PracticaActivity.class);
                    intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    startActivity(intencion);
                    finish();
                }
            }
        });
    }
}
