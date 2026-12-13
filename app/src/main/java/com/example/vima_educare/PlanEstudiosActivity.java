package com.example.vima_educare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class PlanEstudiosActivity extends AppCompatActivity {

    private Spinner spSemestre;
    private LinearLayout listadoUnidades;
    private TextView textoModuloEtiqueta, textoModuloActual;
    private TextView textoUnidades, textoCreditos, textoHoras, textoSemestreActual;
    private int semestreSeleccionado = 0;

    private final String[] romanos = {"I", "II", "III", "IV", "V", "VI"};

    private final int[] modulos = {
            R.string.vima_carrera_modulo_01,
            R.string.vima_carrera_modulo_02,
            R.string.vima_carrera_modulo_03
    };

    // Itinerario formativo de Enfermería Técnica compartido por el instituto.
    // Solo unidades de formación específica; no se inventan las transversales.
    private final String[][] unidades = {
            {"Anatomía Funcional", "Primeros Auxilios", "Asistencia en Inmunizaciones",
                    "Actividades en Epidemiología"},
            {"Educación para la Salud", "Actividades en Salud Pública",
                    "Actividades en Salud Comunitaria"},
            {"Documentación en Salud", "Bioseguridad", "Asistencia Básica Hospitalaria",
                    "Nutrición y Dietas"},
            {"Procedimientos Invasivos y No Invasivos",
                    "Asistencia en la Administración de Medicamentos", "Muestras Biológicas",
                    "Asistencia al Usuario con Patologías", "Asistencia al Usuario Quirúrgico"},
            {"Atención en Salud Materna", "Salud del Niño y Adolescente",
                    "Asistencia al Adulto Mayor", "Asistencia de Enfermería en Salud Mental"},
            {"Asistencia en Fisioterapia y Rehabilitación", "Asistencia en Salud Bucal",
                    "Asistencia en Medicina Alternativa", "Asistencia al Usuario Oncológico"}
    };

    private final int[][] creditos = {
            {4, 4, 4, 4}, {4, 7, 4}, {1, 4, 8, 4},
            {3, 4, 3, 3, 5}, {4, 5, 5, 4}, {5, 3, 4, 5}
    };

    private final int[][] horas = {
            {90, 108, 108, 90}, {90, 162, 108}, {36, 90, 180, 90},
            {72, 90, 72, 72, 126}, {90, 126, 126, 90}, {126, 72, 90, 126}
    };

    private final int[] fondos = {
            R.drawable.bg_tarjeta_carrera,
            R.drawable.bg_tarjeta_aprende,
            R.drawable.bg_tarjeta_practica
    };
    private final int[] colores = {
            R.color.vima_carrera_icono,
            R.color.vima_aprende_icono,
            R.color.vima_practica_icono
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_plan_estudios);

        View vistaPrincipal = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(vistaPrincipal, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        inicializarControles();
        if (savedInstanceState != null) {
            semestreSeleccionado = savedInstanceState.getInt("semestre_seleccionado", 0);
            if (semestreSeleccionado < 0 || semestreSeleccionado >= unidades.length) {
                semestreSeleccionado = 0;
            }
        }
        configurarSelector();
        mostrarSemestre(semestreSeleccionado);
        configurarNavegacion();
    }

    private void inicializarControles() {
        spSemestre = findViewById(R.id.sp_semestre);
        listadoUnidades = findViewById(R.id.listado_unidades);
        textoModuloEtiqueta = findViewById(R.id.texto_modulo_etiqueta);
        textoModuloActual = findViewById(R.id.texto_modulo_actual);
        textoUnidades = findViewById(R.id.texto_unidades);
        textoCreditos = findViewById(R.id.texto_creditos);
        textoHoras = findViewById(R.id.texto_horas);
        textoSemestreActual = findViewById(R.id.texto_semestre_actual);
    }

    private void configurarSelector() {
        ArrayAdapter<CharSequence> adaptador = ArrayAdapter.createFromResource(
                this, R.array.vima_plan_semestres,
                android.R.layout.simple_spinner_item);
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spSemestre.setAdapter(adaptador);
        spSemestre.setSelection(semestreSeleccionado);
        spSemestre.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> padre, View vista, int posicion, long id) {
                mostrarSemestre(posicion);
            }

            @Override
            public void onNothingSelected(AdapterView<?> padre) {
                // Conservamos el semestre que ya se está mostrando.
            }
        });
    }

    private void mostrarSemestre(int posicion) {
        if (posicion < 0 || posicion >= unidades.length) return;
        semestreSeleccionado = posicion;
        int modulo = posicion / 2;
        int color = getColor(colores[modulo]);
        int creditosSemestre = 0;
        int horasSemestre = 0;

        textoModuloEtiqueta.setText(getString(R.string.vima_plan_formato_modulo, romanos[modulo]));
        textoModuloEtiqueta.setTextColor(color);
        textoModuloActual.setText(modulos[modulo]);
        findViewById(R.id.tarjeta_modulo_actual).setBackgroundResource(fondos[modulo]);
        textoSemestreActual.setText(getString(R.string.vima_plan_semestre_actual, romanos[posicion]));

        actualizarColorIndicador(R.id.tarjeta_unidades, R.id.icono_unidades, modulo);
        actualizarColorIndicador(R.id.tarjeta_creditos, R.id.icono_creditos, modulo);
        actualizarColorIndicador(R.id.tarjeta_horas, R.id.icono_horas, modulo);

        listadoUnidades.removeAllViews();
        for (int i = 0; i < unidades[posicion].length; i++) {
            creditosSemestre += creditos[posicion][i];
            horasSemestre += horas[posicion][i];

            View fila = getLayoutInflater().inflate(
                    R.layout.item_unidad_didactica, listadoUnidades, false);
            TextView numero = fila.findViewById(R.id.texto_numero_unidad);
            TextView nombre = fila.findViewById(R.id.texto_nombre_unidad);
            TextView textoCreditoUnidad = fila.findViewById(R.id.texto_creditos_unidad);
            TextView textoHoraUnidad = fila.findViewById(R.id.texto_horas_unidad);

            numero.setText(String.format(Locale.US, "%02d", i + 1));
            numero.setTextColor(color);
            numero.setBackgroundResource(fondos[modulo]);
            nombre.setText(unidades[posicion][i]);
            textoCreditoUnidad.setText(getString(R.string.vima_plan_formato_creditos, creditos[posicion][i]));
            textoHoraUnidad.setText(getString(R.string.vima_plan_formato_horas, horas[posicion][i]));
            listadoUnidades.addView(fila);
        }

        textoUnidades.setText(String.valueOf(unidades[posicion].length));
        textoCreditos.setText(String.valueOf(creditosSemestre));
        textoHoras.setText(String.valueOf(horasSemestre));
    }

    private void actualizarColorIndicador(int tarjetaId, int iconoId, int modulo) {
        findViewById(tarjetaId).setBackgroundResource(fondos[modulo]);
        ImageView icono = findViewById(iconoId);
        icono.setColorFilter(getColor(colores[modulo]));
    }

    private void configurarNavegacion() {
        findViewById(R.id.boton_regresar_carrera).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                regresarCarrera();
            }
        });
        findViewById(R.id.nav_carrera).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                regresarCarrera();
            }
        });
        findViewById(R.id.nav_inicio).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(PlanEstudiosActivity.this, MainActivity.class);
                intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intencion);
                finish();
            }
        });
        findViewById(R.id.nav_aprende).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(PlanEstudiosActivity.this, AprendeActivity.class);
                intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intencion);
            }
        });
        findViewById(R.id.nav_practica).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencion = new Intent(PlanEstudiosActivity.this, PracticaActivity.class);
                intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intencion);
            }
        });
    }

    private void regresarCarrera() {
        Intent intencion = new Intent(this, CarreraActivity.class);
        intencion.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intencion);
        finish();
    }

    @Override
    protected void onSaveInstanceState(Bundle estado) {
        estado.putInt("semestre_seleccionado", semestreSeleccionado);
        super.onSaveInstanceState(estado);
    }
}
