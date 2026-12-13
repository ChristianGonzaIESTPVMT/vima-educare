package com.example.vima_educare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class InstrumentalMedicoActivity extends AppCompatActivity {
    private final Instrumento[] instrumentos = DatosInstrumentos.obtenerInstrumentos();
    private int filtro = 0;
    private String consulta = "";
    private Spinner categorias;
    private EditText buscador;
    private LinearLayout contenedor;
    private TextView contador;
    private View sinResultados;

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
        categorias = findViewById(R.id.spinner_categorias_instrumental);

        if (savedInstanceState != null) {
            filtro = savedInstanceState.getInt("filtro", 0);
            if (filtro < 0 || filtro > 6) filtro = 0;
            consulta = savedInstanceState.getString("consulta", "");
            buscador.setText(savedInstanceState.getString("busqueda", ""));
        }
        configurarFiltros();
        configurarNavegacion();
        mostrarInstrumentos();
    }

    private void configurarFiltros() {
        String[] opciones = new String[7];
        opciones[0] = getString(R.string.vima_ins_todas_categorias);
        for (int i = 1; i < opciones.length; i++) {
            opciones[i] = getString(DatosInstrumentos.nombreFiltro(i));
        }
        ArrayAdapter<String> adaptador = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, opciones);
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorias.setAdapter(adaptador);
        categorias.setSelection(filtro);

        categorias.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> padre, View vista, int posicion, long id) {
                if (filtro != posicion) {
                    filtro = posicion;
                    mostrarInstrumentos();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> padre) { }
        });

        // Aplicar el texto escrito solamente cuando se pulsa Buscar.
        findViewById(R.id.boton_buscar_instrumento).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                consulta = buscador.getText().toString();
                mostrarInstrumentos();
            }
        });
        findViewById(R.id.limpiar_instrumentos).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                consulta = "";
                buscador.setText("");
                filtro = 0;
                categorias.setSelection(0);
                mostrarInstrumentos();
            }
        });
    }

    // Comparar nombres sin distinguir mayúsculas ni tildes.
    private String normalizar(String texto) {
        return texto.trim().toLowerCase(Locale.ROOT)
                .replace('á', 'a').replace('é', 'e')
                .replace('í', 'i').replace('ó', 'o')
                .replace('ú', 'u').replace('ü', 'u')
                .replace('ñ', 'n');
    }

    private void mostrarInstrumentos() {
        String palabra = normalizar(consulta);
        contenedor.removeAllViews();
        int cantidad = 0;
        LinearLayout fila = null;
        for (Instrumento instrumento : instrumentos) {
            boolean coincideCategoria = filtro == 0 || instrumento.categoria == filtro;
            boolean coincideNombre = normalizar(getString(instrumento.nombre)).contains(palabra);
            if (!coincideCategoria || !coincideNombre) continue;

            if (cantidad % 2 == 0) {
                fila = (LinearLayout) getLayoutInflater().inflate(
                        R.layout.fila_instrumentos, contenedor, false);
                contenedor.addView(fila);
            }
            agregarTarjeta(fila, instrumento);
            cantidad++;
        }
        // Mantener dos columnas incluso cuando el último resultado queda solo.
        if (cantidad % 2 != 0 && fila != null) {
            View espacio = getLayoutInflater().inflate(
                    R.layout.espacio_instrumento, fila, false);
            fila.addView(espacio);
        }
        contador.setText(getString(R.string.vima_ins_resultados, cantidad));
        sinResultados.setVisibility(cantidad == 0 ? View.VISIBLE : View.GONE);
    }

    private void agregarTarjeta(LinearLayout fila, Instrumento instrumento) {
        View tarjeta = getLayoutInflater().inflate(R.layout.item_instrumento, fila, false);
        ((ImageView) tarjeta.findViewById(R.id.foto_instrumento)).setImageResource(instrumento.foto);
        ((TextView) tarjeta.findViewById(R.id.categoria_instrumento)).setText(DatosInstrumentos.nombreFiltro(instrumento.categoria));
        ((TextView) tarjeta.findViewById(R.id.nombre_instrumento)).setText(instrumento.nombre);
        ((TextView) tarjeta.findViewById(R.id.breve_instrumento)).setText(instrumento.breve);
        tarjeta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                abrirFicha(instrumento);
            }
        });
        fila.addView(tarjeta);
    }

    private void abrirFicha(Instrumento instrumento) {
        Intent intencion = new Intent(this, DetalleInstrumentoActivity.class);
        intencion.putExtra("id_instrumento", instrumento.id);
        startActivity(intencion);
    }

    private void configurarNavegacion() {
        findViewById(R.id.boton_regresar_instrumental).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        findViewById(R.id.nav_inicio).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                abrirPantalla(MainActivity.class);
            }
        });
        findViewById(R.id.nav_carrera).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                abrirPantalla(CarreraActivity.class);
            }
        });
        findViewById(R.id.nav_aprende).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                abrirPantalla(AprendeActivity.class);
            }
        });
        findViewById(R.id.nav_practica).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                abrirPantalla(PracticaActivity.class);
            }
        });
        findViewById(R.id.boton_cuestionario_instrumental).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(InstrumentalMedicoActivity.this, CuestionarioActivity.class);
                intencion.putExtra(CuestionarioActivity.EXTRA_CUESTIONARIO, "instrumental");
                intencion.putExtra(CuestionarioActivity.EXTRA_ORIGEN, CuestionarioActivity.ORIGEN_INSTRUMENTAL);
                startActivity(intencion);
            }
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
        estado.putString("consulta", consulta);
        super.onSaveInstanceState(estado);
    }
}
