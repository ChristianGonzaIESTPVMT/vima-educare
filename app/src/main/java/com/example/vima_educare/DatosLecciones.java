package com.example.vima_educare;

public class DatosLecciones {
    // Identificadores permanentes para el progreso en SQLite.
    private static final Leccion[] SIGNOS_VITALES = {
            new Leccion("signos_01", R.string.vima_sig_fundamentos_titulo,
                    R.string.vima_sig_fundamentos_desc, R.drawable.leccion_fundamentos),
            new Leccion("signos_02", R.string.vima_sig_temperatura_titulo,
                    R.string.vima_sig_temperatura_desc, R.drawable.leccion_temperatura),
            new Leccion("signos_03", R.string.vima_sig_pulso_titulo,
                    R.string.vima_sig_pulso_desc, R.drawable.leccion_pulso),
            new Leccion("signos_04", R.string.vima_sig_respiracion_titulo,
                    R.string.vima_sig_respiracion_desc, R.drawable.leccion_respiracion),
            new Leccion("signos_05", R.string.vima_sig_presion_arterial_titulo,
                    R.string.vima_sig_presion_arterial_desc, R.drawable.leccion_presion_arterial),
            new Leccion("signos_06", R.string.vima_sig_saturacion_titulo,
                    R.string.vima_sig_saturacion_desc, R.drawable.leccion_saturacion)
    };

    public static Leccion[] obtenerSignosVitales() {
        return SIGNOS_VITALES.clone();
    }

    public static Leccion buscarLeccion(String id) {
        for (Leccion leccion : SIGNOS_VITALES) {
            if (leccion.id.equals(id)) return leccion;
        }
        return null;
    }
}
