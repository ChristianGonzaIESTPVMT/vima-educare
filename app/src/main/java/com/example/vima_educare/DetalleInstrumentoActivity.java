package com.example.vima_educare;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetalleInstrumentoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detalle_instrumento);
        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        int idInstrumento = getIntent().getIntExtra("id_instrumento", -1);
        Instrumento instrumento = DatosInstrumentos.buscarInstrumento(idInstrumento);
        if (instrumento == null) {
            Toast.makeText(this, R.string.vima_ins_invalido, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        ((ImageView) findViewById(R.id.foto_detalle_instrumento)).setImageResource(instrumento.foto);
        ((TextView) findViewById(R.id.categoria_detalle_instrumento)).setText(DatosInstrumentos.nombreCategoria(instrumento.categoria));
        ((TextView) findViewById(R.id.nombre_detalle_instrumento)).setText(instrumento.nombre);
        ((TextView) findViewById(R.id.detalle_definicion)).setText(instrumento.definicion);
        ((TextView) findViewById(R.id.detalle_finalidad)).setText(instrumento.finalidad);
        ((TextView) findViewById(R.id.detalle_cuidado)).setText(instrumento.cuidado);
        findViewById(R.id.regresar_catalogo_instrumentos).setOnClickListener(v -> finish());
        findViewById(R.id.volver_catalogo_instrumentos).setOnClickListener(v -> finish());
    }
}
