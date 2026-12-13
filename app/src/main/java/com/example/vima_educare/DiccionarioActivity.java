package com.example.vima_educare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;

public class DiccionarioActivity extends AppCompatActivity {
    private final Termino[] terminos = DatosDiccionario.obtenerTerminos();
    private final ArrayList<Termino> resultados = new ArrayList<>();
    private EditText buscador;
    private TextView contador, tituloListado;
    private View sinResultados;
    private TerminoAdapter adaptador;
    private String consulta = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_diccionario);
        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            Insets teclado = insets.getInsets(WindowInsetsCompat.Type.ime());
            vista.setPadding(barras.left, barras.top, barras.right, Math.max(barras.bottom, teclado.bottom));
            return insets;
        });

        ListView listado = findViewById(R.id.listado_diccionario);
        View cabecera = getLayoutInflater().inflate(R.layout.cabecera_diccionario, listado, false);
        View pie = getLayoutInflater().inflate(R.layout.pie_signos_vitales, listado, false);
        listado.addHeaderView(cabecera, null, false);
        listado.addFooterView(pie, null, false);
        listado.setItemsCanFocus(true);
        buscador = cabecera.findViewById(R.id.buscar_termino);
        contador = cabecera.findViewById(R.id.texto_resultados_diccionario);
        tituloListado = cabecera.findViewById(R.id.titulo_listado_diccionario);
        sinResultados = cabecera.findViewById(R.id.sin_terminos);
        adaptador = new TerminoAdapter(this, resultados);
        listado.setAdapter(adaptador);

        cabecera.findViewById(R.id.boton_regresar_cuidados).setOnClickListener(v -> finish());
        cabecera.findViewById(R.id.boton_buscar_termino).setOnClickListener(v -> {
            consulta = buscador.getText().toString();
            mostrarTerminos();
        });
        cabecera.findViewById(R.id.boton_mostrar_todos).setOnClickListener(v -> {
            buscador.setText("");
            consulta = "";
            mostrarTerminos();
        });
        if (savedInstanceState != null) {
            consulta = savedInstanceState.getString("consulta_diccionario", "");
            buscador.setText(savedInstanceState.getString("entrada_diccionario", ""));
        }
        mostrarTerminos();
        configurarNavegacion();
    }

    // La búsqueda se ejecuta solamente al pulsar el botón Buscar.
    private void mostrarTerminos() {
        String palabra = DatosDiccionario.normalizar(consulta);
        resultados.clear();
        for (Termino termino : terminos) {
            String nombre = DatosDiccionario.normalizar(termino.nombre);
            String abreviatura = DatosDiccionario.normalizar(termino.abreviatura);
            if (nombre.contains(palabra) || abreviatura.contains(palabra)) {
                resultados.add(termino);
            }
        }
        adaptador.notifyDataSetChanged();
        contador.setText(getString(R.string.vima_dic_resultados, resultados.size(), terminos.length));
        tituloListado.setText(palabra.isEmpty() ? R.string.vima_dic_listado : R.string.vima_dic_busqueda_resultados);
        sinResultados.setVisibility(resultados.isEmpty() ? View.VISIBLE : View.GONE);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putString("consulta_diccionario", consulta);
        outState.putString("entrada_diccionario", buscador.getText().toString());
        super.onSaveInstanceState(outState);
    }

    private void configurarNavegacion() {
        findViewById(R.id.nav_inicio).setOnClickListener(v -> abrirPantalla(MainActivity.class));
        findViewById(R.id.nav_carrera).setOnClickListener(v -> abrirPantalla(CarreraActivity.class));
        findViewById(R.id.nav_aprende).setOnClickListener(v -> abrirPantalla(AprendeActivity.class));
        findViewById(R.id.nav_practica).setOnClickListener(v -> Toast.makeText(this,
                R.string.vima_mensaje_practica_pendiente, Toast.LENGTH_SHORT).show());
    }

    private void abrirPantalla(Class<?> destino) {
        Intent intencion = new Intent(this, destino);
        intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intencion);
        finish();
    }
}
