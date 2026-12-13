package com.example.vima_educare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.LinearLayout;

public class ResultadosActivity extends AppCompatActivity {
    public static final String EXTRA_DESDE_HISTORIAL = "desde_historial";
    private ResultadoEvaluacion resultado;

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
        findViewById(R.id.boton_revisar_respuestas).setOnClickListener(v -> {
            Intent intencion = new Intent(this, RevisarRespuestasActivity.class);
            intencion.putExtra(ResultadoEvaluacion.EXTRA_ID, resultado.id);
            startActivity(intencion);
        });
        findViewById(R.id.boton_reintentar_resultado).setOnClickListener(v -> {
            Intent intencion = new Intent(this, CuestionarioActivity.class);
            intencion.putExtra(CuestionarioActivity.EXTRA_CUESTIONARIO, resultado.idCuestionario);
            startActivity(intencion);
            finish();
        });
        boolean desdeHistorial = getIntent().getBooleanExtra(EXTRA_DESDE_HISTORIAL, false);
        if (desdeHistorial) {
            ((TextView) findViewById(R.id.boton_volver_practica)).setText(R.string.vima_mie_volver_historial);
        }
        findViewById(R.id.boton_volver_practica).setOnClickListener(v -> {
            if (desdeHistorial) {
                finish();
                return;
            }
            Intent intencion = new Intent(this, PracticaActivity.class);
            intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intencion);
            finish();
        });
    }
}
