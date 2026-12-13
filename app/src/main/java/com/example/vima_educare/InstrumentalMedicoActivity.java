package com.example.vima_educare;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.Normalizer;
import java.util.Locale;

public class InstrumentalMedicoActivity extends AppCompatActivity {
    private final Instrumento[] instrumentos = DatosInstrumentos.obtenerInstrumentos();
    private final int[] idsFiltros = {
            R.id.filtro_instrumento_0, R.id.filtro_instrumento_1, R.id.filtro_instrumento_2,
            R.id.filtro_instrumento_3, R.id.filtro_instrumento_4, R.id.filtro_instrumento_5,
            R.id.filtro_instrumento_6
    };
    private int filtro = 0;
    private EditText buscador;
    private LinearLayout contenedor;
    private TextView contador;
    private View sinResultados, limpiar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_instrumental_medico);
        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            Insets teclado = insets.getInsets(WindowInsetsCompat.Type.ime());
            vista.setPadding(barras.left, barras.top, barras.right, Math.max(barras.bottom, teclado.bottom));
            return insets;
        });
        buscador = findViewById(R.id.buscar_instrumento);
        contenedor = findViewById(R.id.contenedor_instrumentos);
        contador = findViewById(R.id.texto_resultados_instrumentos);
        sinResultados = findViewById(R.id.sin_instrumentos);
        limpiar = findViewById(R.id.limpiar_instrumentos);

        if (savedInstanceState != null) {
            filtro = savedInstanceState.getInt("filtro", 0);
            if (filtro < 0 || filtro >= idsFiltros.length) filtro = 0;
            buscador.setText(savedInstanceState.getString("busqueda", ""));
        }
        configurarFiltros();
        configurarNavegacion();
        mostrarInstrumentos();
    }

    private void configurarFiltros() {
        for (int i = 0; i < idsFiltros.length; i++) {
            final int categoria = i;
            findViewById(idsFiltros[i]).setOnClickListener(v -> {
                filtro = categoria;
                mostrarInstrumentos();
            });
        }
        buscador.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                mostrarInstrumentos();
            }
            @Override
            public void afterTextChanged(Editable s) { }
        });
        limpiar.setOnClickListener(v -> {
            filtro = 0;
            buscador.setText("");
            mostrarInstrumentos();
        });
    }

    private String normalizar(String texto) {
        return Normalizer.normalize(texto.toLowerCase(Locale.ROOT), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "").trim();
    }

    private void mostrarInstrumentos() {
        String consulta = normalizar(buscador.getText().toString());
        for (int i = 0; i < idsFiltros.length; i++) {
            TextView opcion = findViewById(idsFiltros[i]);
            boolean activo = i == filtro;
            opcion.setBackgroundResource(activo ? R.drawable.bg_nav_seleccionado : R.drawable.bg_tarjeta_instituto);
            opcion.setTextColor(ContextCompat.getColor(this, activo ? R.color.vima_turquesa_profundo : R.color.vima_texto_secundario));
            opcion.setSelected(activo);
        }

        contenedor.removeAllViews();
        int cantidad = 0;
        LinearLayout fila = null;
        for (Instrumento instrumento : instrumentos) {
            boolean coincideCategoria = filtro == 0 || instrumento.categoria == filtro;
            boolean coincideNombre = normalizar(getString(instrumento.nombre)).contains(consulta);
            if (!coincideCategoria || !coincideNombre) continue;

            if (cantidad % 2 == 0) {
                fila = new LinearLayout(this);
                fila.setOrientation(LinearLayout.HORIZONTAL);
                fila.setClipChildren(false);
                fila.setClipToPadding(false);
                contenedor.addView(fila, new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
            }
            View tarjeta = getLayoutInflater().inflate(R.layout.item_instrumento, fila, false);
            ((ImageView) tarjeta.findViewById(R.id.foto_instrumento)).setImageResource(instrumento.foto);
            ((TextView) tarjeta.findViewById(R.id.categoria_instrumento)).setText(DatosInstrumentos.nombreFiltro(instrumento.categoria));
            ((TextView) tarjeta.findViewById(R.id.nombre_instrumento)).setText(instrumento.nombre);
            ((TextView) tarjeta.findViewById(R.id.breve_instrumento)).setText(instrumento.breve);
            tarjeta.setOnClickListener(v -> abrirFicha(instrumento));
            fila.addView(tarjeta);
            cantidad++;
        }
        // Mantener dos columnas incluso cuando el último resultado queda solo.
        if (cantidad % 2 != 0 && fila != null) {
            View espacio = new View(this);
            LinearLayout.LayoutParams parametros = new LinearLayout.LayoutParams(0, 0, 1f);
            int margen = Math.round(4 * getResources().getDisplayMetrics().density);
            parametros.setMargins(margen, margen, margen, margen);
            fila.addView(espacio, parametros);
        }
        contador.setText(getString(R.string.vima_ins_resultados, cantidad));
        sinResultados.setVisibility(cantidad == 0 ? View.VISIBLE : View.GONE);
        limpiar.setVisibility(filtro != 0 || buscador.length() > 0 ? View.VISIBLE : View.GONE);
    }

    private void abrirFicha(Instrumento instrumento) {
        Intent intencion = new Intent(this, DetalleInstrumentoActivity.class);
        intencion.putExtra("id_instrumento", instrumento.id);
        startActivity(intencion);
    }

    private void configurarNavegacion() {
        findViewById(R.id.boton_regresar_instrumental).setOnClickListener(v -> finish());
        findViewById(R.id.nav_inicio).setOnClickListener(v -> abrirPantalla(MainActivity.class));
        findViewById(R.id.nav_carrera).setOnClickListener(v -> abrirPantalla(CarreraActivity.class));
        findViewById(R.id.nav_aprende).setOnClickListener(v -> abrirPantalla(AprendeActivity.class));
        findViewById(R.id.nav_practica).setOnClickListener(v -> abrirPantalla(PracticaActivity.class));
        findViewById(R.id.boton_cuestionario_instrumental).setOnClickListener(v -> {
            Intent intencion = new Intent(this, CuestionarioActivity.class);
            intencion.putExtra(CuestionarioActivity.EXTRA_CUESTIONARIO, "instrumental");
            startActivity(intencion);
        });
    }

    private void abrirPantalla(Class<?> destino) {
        Intent intencion = new Intent(this, destino);
        intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intencion);
        finish();
    }

    @Override
    protected void onSaveInstanceState(Bundle estado) {
        estado.putInt("filtro", filtro);
        estado.putString("busqueda", buscador.getText().toString());
        super.onSaveInstanceState(estado);
    }
}
