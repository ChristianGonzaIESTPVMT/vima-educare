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
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;

public class ListadoCompetenciasActivity extends AppCompatActivity {
    private int modulo;
    private int color, colorSeparador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_listado_competencias);
        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        modulo = getIntent().getIntExtra(DatosCompetencias.EXTRA_MODULO, -1);
        if (!DatosCompetencias.moduloValido(modulo)) {
            Toast.makeText(this, R.string.vima_comp_error, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        color = ContextCompat.getColor(this, DatosCompetencias.COLORES[modulo]);
        colorSeparador = ContextCompat.getColor(this, DatosCompetencias.SEPARADORES[modulo]);
        configurarListado();
        configurarNavegacion();
    }

    private void configurarListado() {
        ListView listado = findViewById(R.id.listado_competencias);
        View cabecera = getLayoutInflater().inflate(R.layout.cabecera_listado_competencias, listado, false);
        View pie = getLayoutInflater().inflate(R.layout.pie_listado_competencias, listado, false);
        configurarCabecera(cabecera);
        listado.addHeaderView(cabecera, null, false);
        listado.addFooterView(pie, null, false);
        Competencia[] competencias = DatosCompetencias.obtener(modulo);
        listado.setAdapter(new AdaptadorCompetencias(competencias));
        listado.setOnItemClickListener((padre, vista, posicion, id) -> {
            int indice = posicion - listado.getHeaderViewsCount();
            if (indice >= 0 && indice < competencias.length) {
                Intent intencion = new Intent(this, DetalleCompetenciaActivity.class);
                intencion.putExtra(DatosCompetencias.EXTRA_MODULO, modulo);
                intencion.putExtra(DatosCompetencias.EXTRA_COMPETENCIA, indice);
                startActivity(intencion);
            }
        });
    }

    private void configurarCabecera(View cabecera) {
        cabecera.findViewById(R.id.boton_regresar_catalogo).setOnClickListener(v -> finish());
        cabecera.findViewById(R.id.tarjeta_resumen_modulo).setBackgroundResource(DatosCompetencias.FONDOS[modulo]);
        ((ImageView) cabecera.findViewById(R.id.foto_modulo_listado)).setImageResource(DatosCompetencias.FOTOS[modulo]);
        colocarTexto(cabecera, R.id.texto_etiqueta_modulo, DatosCompetencias.ETIQUETAS[modulo], true);
        colocarTexto(cabecera, R.id.texto_nombre_modulo, DatosCompetencias.NOMBRES[modulo], false);
        colocarTexto(cabecera, R.id.texto_descripcion_modulo, DatosCompetencias.DESCRIPCIONES[modulo], false);
        colocarTexto(cabecera, R.id.texto_cantidad_modulo, DatosCompetencias.CANTIDADES[modulo], true);
        colocarTexto(cabecera, R.id.texto_semestres_modulo, DatosCompetencias.SEMESTRES[modulo], true);
        cabecera.findViewById(R.id.separador_modulo).setBackgroundColor(colorSeparador);
        ((ImageView) cabecera.findViewById(R.id.icono_cantidad_modulo)).setColorFilter(color);
        ((ImageView) cabecera.findViewById(R.id.icono_semestres_modulo)).setColorFilter(color);
    }

    private void colocarTexto(View contenedor, int id, int recurso, boolean usarColor) {
        TextView texto = contenedor.findViewById(id);
        texto.setText(recurso);
        if (usarColor) texto.setTextColor(color);
    }

    private class AdaptadorCompetencias extends ArrayAdapter<Competencia> {
        AdaptadorCompetencias(Competencia[] competencias) {
            super(ListadoCompetenciasActivity.this, R.layout.item_competencia, competencias);
        }

        @Override
        public View getView(int posicion, View vista, ViewGroup padre) {
            if (vista == null) {
                vista = getLayoutInflater().inflate(R.layout.item_competencia, padre, false);
            }
            Competencia competencia = getItem(posicion);
            TextView numero = vista.findViewById(R.id.texto_numero_competencia);
            TextView nombre = vista.findViewById(R.id.texto_nombre_competencia);
            ImageView icono = vista.findViewById(R.id.icono_competencia);
            ImageView flecha = vista.findViewById(R.id.flecha_competencia);
            numero.setText(getString(R.string.vima_comp_numero, posicion + 1));
            numero.setTextColor(color);
            nombre.setText(competencia.nombre);
            icono.setImageResource(competencia.icono);
            icono.setColorFilter(color);
            flecha.setColorFilter(color);
            vista.findViewById(R.id.circulo_competencia).setBackgroundResource(DatosCompetencias.CIRCULOS[modulo]);
            vista.findViewById(R.id.separador_competencia).setBackgroundColor(colorSeparador);
            return vista;
        }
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
