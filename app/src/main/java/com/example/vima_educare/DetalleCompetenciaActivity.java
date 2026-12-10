package com.example.vima_educare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;

public class DetalleCompetenciaActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detalle_competencia);
        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        int modulo = getIntent().getIntExtra(DatosCompetencias.EXTRA_MODULO, -1);
        int indice = getIntent().getIntExtra(DatosCompetencias.EXTRA_COMPETENCIA, -1);
        Competencia[] competencias = DatosCompetencias.obtener(modulo);
        if (indice < 0 || indice >= competencias.length) {
            Toast.makeText(this, R.string.vima_comp_error, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        mostrarCompetencia(modulo, indice, competencias[indice]);
        findViewById(R.id.boton_regresar_listado).setOnClickListener(v -> finish());
    }

    private void mostrarCompetencia(int modulo, int indice, Competencia competencia) {
        findViewById(R.id.tarjeta_detalle_competencia).setBackgroundResource(DatosCompetencias.FONDOS[modulo]);
        ((ImageView) findViewById(R.id.foto_detalle_competencia)).setImageResource(DatosCompetencias.FOTOS[modulo]);
        TextView etiqueta = findViewById(R.id.texto_detalle_etiqueta);
        etiqueta.setText(getString(R.string.vima_comp_numero, indice + 1));
        etiqueta.setTextColor(ContextCompat.getColor(this, DatosCompetencias.COLORES[modulo]));
        colocarTexto(R.id.texto_detalle_titulo, competencia.nombre);
        colocarTexto(R.id.texto_detalle_modulo, getString(DatosCompetencias.NOMBRES[modulo]));
        colocarTexto(R.id.texto_detalle_descripcion, competencia.descripcion);
        colocarTexto(R.id.texto_detalle_capacidades, competencia.capacidades);
        colocarTexto(R.id.texto_detalle_aplicacion, competencia.aplicacion);
        colocarTexto(R.id.texto_detalle_unidades, competencia.unidades);
        colocarTexto(R.id.texto_detalle_recordar, competencia.recordar);
    }

    private void colocarTexto(int id, String contenido) {
        ((TextView) findViewById(id)).setText(contenido);
    }
}
