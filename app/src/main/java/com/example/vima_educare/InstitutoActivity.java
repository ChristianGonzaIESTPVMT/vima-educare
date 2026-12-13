package com.example.vima_educare;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class InstitutoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_instituto);

        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        configurarEnlaces();
        configurarNavegacion();
    }

    private void configurarEnlaces() {
        configurarEnlace(R.id.acceso_computacion, R.string.vima_inst_computacion_url, Intent.ACTION_VIEW);
        configurarEnlace(R.id.acceso_cosmetica, R.string.vima_inst_cosmetica_url, Intent.ACTION_VIEW);
        configurarEnlace(R.id.acceso_enfermeria, R.string.vima_inst_enfermeria_url, Intent.ACTION_VIEW);
        configurarEnlace(R.id.acceso_industrias, R.string.vima_inst_industrias_url, Intent.ACTION_VIEW);
        configurarEnlace(R.id.acceso_admision, R.string.vima_inst_admision_url, Intent.ACTION_VIEW);
        configurarEnlace(R.id.acceso_ubicacion, R.string.vima_inst_ubicacion_url, Intent.ACTION_VIEW);
        configurarEnlace(R.id.acceso_web, R.string.vima_inst_web_url, Intent.ACTION_VIEW);
        configurarEnlace(R.id.acceso_facebook, R.string.vima_inst_facebook_url, Intent.ACTION_VIEW);
        configurarEnlace(R.id.acceso_telefono, R.string.vima_inst_telefono_url, Intent.ACTION_DIAL);
        configurarEnlace(R.id.acceso_correo, R.string.vima_inst_correo_url, Intent.ACTION_SENDTO);
    }

    private void configurarEnlace(int id, int recursoUrl, String accion) {
        findViewById(id).setOnClickListener(v -> {
            Uri direccion = Uri.parse(getString(recursoUrl));
            Intent intencion = new Intent(accion, direccion);
            try {
                startActivity(intencion);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, R.string.vima_inst_error_enlace, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void configurarNavegacion() {
        findViewById(R.id.boton_regresar_inicio).setOnClickListener(v -> finish());
        findViewById(R.id.nav_inicio).setOnClickListener(v -> finish());
        findViewById(R.id.nav_carrera).setOnClickListener(v -> {
            Intent intencion = new Intent(this, CarreraActivity.class);
            startActivity(intencion);
            finish();
        });
        findViewById(R.id.nav_aprende).setOnClickListener(v -> {
            Intent intencion = new Intent(this, AprendeActivity.class);
            intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intencion);
        });
        findViewById(R.id.nav_practica).setOnClickListener(v -> {
            Intent intencion = new Intent(this, PracticaActivity.class);
            intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intencion);
        });
    }
}
