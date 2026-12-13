package com.example.vima_educare;

import java.util.ArrayList;
import java.util.Random;

public class DatosPreguntas {
    private static final Pregunta[] BANCO = {
        new Pregunta("VIT-01-01", "signos_01", R.string.vima_preg_vit_01_01_enunciado,
                new int[]{R.string.vima_preg_vit_01_01_a, R.string.vima_preg_vit_01_01_b, R.string.vima_preg_vit_01_01_c, R.string.vima_preg_vit_01_01_d}, 0, R.string.vima_preg_vit_01_01_explicacion),
        new Pregunta("VIT-01-02", "signos_01", R.string.vima_preg_vit_01_02_enunciado,
                new int[]{R.string.vima_preg_vit_01_02_a, R.string.vima_preg_vit_01_02_b, R.string.vima_preg_vit_01_02_c, R.string.vima_preg_vit_01_02_d}, 2, R.string.vima_preg_vit_01_02_explicacion),
        new Pregunta("VIT-01-03", "signos_01", R.string.vima_preg_vit_01_03_enunciado,
                new int[]{R.string.vima_preg_vit_01_03_a, R.string.vima_preg_vit_01_03_b, R.string.vima_preg_vit_01_03_c, R.string.vima_preg_vit_01_03_d}, 1, R.string.vima_preg_vit_01_03_explicacion),
        new Pregunta("VIT-01-04", "signos_01", R.string.vima_preg_vit_01_04_enunciado,
                new int[]{R.string.vima_preg_vit_01_04_a, R.string.vima_preg_vit_01_04_b, R.string.vima_preg_vit_01_04_c, R.string.vima_preg_vit_01_04_d}, 3, R.string.vima_preg_vit_01_04_explicacion),
        new Pregunta("VIT-01-05", "signos_01", R.string.vima_preg_vit_01_05_enunciado,
                new int[]{R.string.vima_preg_vit_01_05_a, R.string.vima_preg_vit_01_05_b, R.string.vima_preg_vit_01_05_c, R.string.vima_preg_vit_01_05_d}, 0, R.string.vima_preg_vit_01_05_explicacion),
        new Pregunta("VIT-02-01", "signos_02", R.string.vima_preg_vit_02_01_enunciado,
                new int[]{R.string.vima_preg_vit_02_01_a, R.string.vima_preg_vit_02_01_b, R.string.vima_preg_vit_02_01_c, R.string.vima_preg_vit_02_01_d}, 2, R.string.vima_preg_vit_02_01_explicacion),
        new Pregunta("VIT-02-02", "signos_02", R.string.vima_preg_vit_02_02_enunciado,
                new int[]{R.string.vima_preg_vit_02_02_a, R.string.vima_preg_vit_02_02_b, R.string.vima_preg_vit_02_02_c, R.string.vima_preg_vit_02_02_d}, 0, R.string.vima_preg_vit_02_02_explicacion),
        new Pregunta("VIT-02-03", "signos_02", R.string.vima_preg_vit_02_03_enunciado,
                new int[]{R.string.vima_preg_vit_02_03_a, R.string.vima_preg_vit_02_03_b, R.string.vima_preg_vit_02_03_c, R.string.vima_preg_vit_02_03_d}, 3, R.string.vima_preg_vit_02_03_explicacion),
        new Pregunta("VIT-02-04", "signos_02", R.string.vima_preg_vit_02_04_enunciado,
                new int[]{R.string.vima_preg_vit_02_04_a, R.string.vima_preg_vit_02_04_b, R.string.vima_preg_vit_02_04_c, R.string.vima_preg_vit_02_04_d}, 1, R.string.vima_preg_vit_02_04_explicacion),
        new Pregunta("VIT-02-05", "signos_02", R.string.vima_preg_vit_02_05_enunciado,
                new int[]{R.string.vima_preg_vit_02_05_a, R.string.vima_preg_vit_02_05_b, R.string.vima_preg_vit_02_05_c, R.string.vima_preg_vit_02_05_d}, 2, R.string.vima_preg_vit_02_05_explicacion),
        new Pregunta("VIT-03-01", "signos_03", R.string.vima_preg_vit_03_01_enunciado,
                new int[]{R.string.vima_preg_vit_03_01_a, R.string.vima_preg_vit_03_01_b, R.string.vima_preg_vit_03_01_c, R.string.vima_preg_vit_03_01_d}, 1, R.string.vima_preg_vit_03_01_explicacion),
        new Pregunta("VIT-03-02", "signos_03", R.string.vima_preg_vit_03_02_enunciado,
                new int[]{R.string.vima_preg_vit_03_02_a, R.string.vima_preg_vit_03_02_b, R.string.vima_preg_vit_03_02_c, R.string.vima_preg_vit_03_02_d}, 3, R.string.vima_preg_vit_03_02_explicacion),
        new Pregunta("VIT-03-03", "signos_03", R.string.vima_preg_vit_03_03_enunciado,
                new int[]{R.string.vima_preg_vit_03_03_a, R.string.vima_preg_vit_03_03_b, R.string.vima_preg_vit_03_03_c, R.string.vima_preg_vit_03_03_d}, 0, R.string.vima_preg_vit_03_03_explicacion),
        new Pregunta("VIT-03-04", "signos_03", R.string.vima_preg_vit_03_04_enunciado,
                new int[]{R.string.vima_preg_vit_03_04_a, R.string.vima_preg_vit_03_04_b, R.string.vima_preg_vit_03_04_c, R.string.vima_preg_vit_03_04_d}, 2, R.string.vima_preg_vit_03_04_explicacion),
        new Pregunta("VIT-03-05", "signos_03", R.string.vima_preg_vit_03_05_enunciado,
                new int[]{R.string.vima_preg_vit_03_05_a, R.string.vima_preg_vit_03_05_b, R.string.vima_preg_vit_03_05_c, R.string.vima_preg_vit_03_05_d}, 0, R.string.vima_preg_vit_03_05_explicacion),
        new Pregunta("VIT-04-01", "signos_04", R.string.vima_preg_vit_04_01_enunciado,
                new int[]{R.string.vima_preg_vit_04_01_a, R.string.vima_preg_vit_04_01_b, R.string.vima_preg_vit_04_01_c, R.string.vima_preg_vit_04_01_d}, 3, R.string.vima_preg_vit_04_01_explicacion),
        new Pregunta("VIT-04-02", "signos_04", R.string.vima_preg_vit_04_02_enunciado,
                new int[]{R.string.vima_preg_vit_04_02_a, R.string.vima_preg_vit_04_02_b, R.string.vima_preg_vit_04_02_c, R.string.vima_preg_vit_04_02_d}, 1, R.string.vima_preg_vit_04_02_explicacion),
        new Pregunta("VIT-04-03", "signos_04", R.string.vima_preg_vit_04_03_enunciado,
                new int[]{R.string.vima_preg_vit_04_03_a, R.string.vima_preg_vit_04_03_b, R.string.vima_preg_vit_04_03_c, R.string.vima_preg_vit_04_03_d}, 2, R.string.vima_preg_vit_04_03_explicacion),
        new Pregunta("VIT-04-04", "signos_04", R.string.vima_preg_vit_04_04_enunciado,
                new int[]{R.string.vima_preg_vit_04_04_a, R.string.vima_preg_vit_04_04_b, R.string.vima_preg_vit_04_04_c, R.string.vima_preg_vit_04_04_d}, 0, R.string.vima_preg_vit_04_04_explicacion),
        new Pregunta("VIT-04-05", "signos_04", R.string.vima_preg_vit_04_05_enunciado,
                new int[]{R.string.vima_preg_vit_04_05_a, R.string.vima_preg_vit_04_05_b, R.string.vima_preg_vit_04_05_c, R.string.vima_preg_vit_04_05_d}, 3, R.string.vima_preg_vit_04_05_explicacion),
        new Pregunta("VIT-05-01", "signos_05", R.string.vima_preg_vit_05_01_enunciado,
                new int[]{R.string.vima_preg_vit_05_01_a, R.string.vima_preg_vit_05_01_b, R.string.vima_preg_vit_05_01_c, R.string.vima_preg_vit_05_01_d}, 1, R.string.vima_preg_vit_05_01_explicacion),
        new Pregunta("VIT-05-02", "signos_05", R.string.vima_preg_vit_05_02_enunciado,
                new int[]{R.string.vima_preg_vit_05_02_a, R.string.vima_preg_vit_05_02_b, R.string.vima_preg_vit_05_02_c, R.string.vima_preg_vit_05_02_d}, 0, R.string.vima_preg_vit_05_02_explicacion),
        new Pregunta("VIT-05-03", "signos_05", R.string.vima_preg_vit_05_03_enunciado,
                new int[]{R.string.vima_preg_vit_05_03_a, R.string.vima_preg_vit_05_03_b, R.string.vima_preg_vit_05_03_c, R.string.vima_preg_vit_05_03_d}, 3, R.string.vima_preg_vit_05_03_explicacion),
        new Pregunta("VIT-05-04", "signos_05", R.string.vima_preg_vit_05_04_enunciado,
                new int[]{R.string.vima_preg_vit_05_04_a, R.string.vima_preg_vit_05_04_b, R.string.vima_preg_vit_05_04_c, R.string.vima_preg_vit_05_04_d}, 2, R.string.vima_preg_vit_05_04_explicacion),
        new Pregunta("VIT-05-05", "signos_05", R.string.vima_preg_vit_05_05_enunciado,
                new int[]{R.string.vima_preg_vit_05_05_a, R.string.vima_preg_vit_05_05_b, R.string.vima_preg_vit_05_05_c, R.string.vima_preg_vit_05_05_d}, 1, R.string.vima_preg_vit_05_05_explicacion),
        new Pregunta("VIT-06-01", "signos_06", R.string.vima_preg_vit_06_01_enunciado,
                new int[]{R.string.vima_preg_vit_06_01_a, R.string.vima_preg_vit_06_01_b, R.string.vima_preg_vit_06_01_c, R.string.vima_preg_vit_06_01_d}, 2, R.string.vima_preg_vit_06_01_explicacion),
        new Pregunta("VIT-06-02", "signos_06", R.string.vima_preg_vit_06_02_enunciado,
                new int[]{R.string.vima_preg_vit_06_02_a, R.string.vima_preg_vit_06_02_b, R.string.vima_preg_vit_06_02_c, R.string.vima_preg_vit_06_02_d}, 0, R.string.vima_preg_vit_06_02_explicacion),
        new Pregunta("VIT-06-03", "signos_06", R.string.vima_preg_vit_06_03_enunciado,
                new int[]{R.string.vima_preg_vit_06_03_a, R.string.vima_preg_vit_06_03_b, R.string.vima_preg_vit_06_03_c, R.string.vima_preg_vit_06_03_d}, 3, R.string.vima_preg_vit_06_03_explicacion),
        new Pregunta("VIT-06-04", "signos_06", R.string.vima_preg_vit_06_04_enunciado,
                new int[]{R.string.vima_preg_vit_06_04_a, R.string.vima_preg_vit_06_04_b, R.string.vima_preg_vit_06_04_c, R.string.vima_preg_vit_06_04_d}, 1, R.string.vima_preg_vit_06_04_explicacion),
        new Pregunta("VIT-06-05", "signos_06", R.string.vima_preg_vit_06_05_enunciado,
                new int[]{R.string.vima_preg_vit_06_05_a, R.string.vima_preg_vit_06_05_b, R.string.vima_preg_vit_06_05_c, R.string.vima_preg_vit_06_05_d}, 2, R.string.vima_preg_vit_06_05_explicacion),
        new Pregunta("IMED-01", "instrumental", R.string.vima_preg_imed_01_enunciado,
                new int[]{R.string.vima_preg_imed_01_a, R.string.vima_preg_imed_01_b, R.string.vima_preg_imed_01_c, R.string.vima_preg_imed_01_d}, 2, R.string.vima_preg_imed_01_explicacion),
        new Pregunta("IMED-02", "instrumental", R.string.vima_preg_imed_02_enunciado,
                new int[]{R.string.vima_preg_imed_02_a, R.string.vima_preg_imed_02_b, R.string.vima_preg_imed_02_c, R.string.vima_preg_imed_02_d}, 0, R.string.vima_preg_imed_02_explicacion),
        new Pregunta("IMED-03", "instrumental", R.string.vima_preg_imed_03_enunciado,
                new int[]{R.string.vima_preg_imed_03_a, R.string.vima_preg_imed_03_b, R.string.vima_preg_imed_03_c, R.string.vima_preg_imed_03_d}, 1, R.string.vima_preg_imed_03_explicacion),
        new Pregunta("IMED-04", "instrumental", R.string.vima_preg_imed_04_enunciado,
                new int[]{R.string.vima_preg_imed_04_a, R.string.vima_preg_imed_04_b, R.string.vima_preg_imed_04_c, R.string.vima_preg_imed_04_d}, 2, R.string.vima_preg_imed_04_explicacion),
        new Pregunta("IMED-05", "instrumental", R.string.vima_preg_imed_05_enunciado,
                new int[]{R.string.vima_preg_imed_05_a, R.string.vima_preg_imed_05_b, R.string.vima_preg_imed_05_c, R.string.vima_preg_imed_05_d}, 3, R.string.vima_preg_imed_05_explicacion),
        new Pregunta("IMED-06", "instrumental", R.string.vima_preg_imed_06_enunciado,
                new int[]{R.string.vima_preg_imed_06_a, R.string.vima_preg_imed_06_b, R.string.vima_preg_imed_06_c, R.string.vima_preg_imed_06_d}, 1, R.string.vima_preg_imed_06_explicacion),
        new Pregunta("IMED-07", "instrumental", R.string.vima_preg_imed_07_enunciado,
                new int[]{R.string.vima_preg_imed_07_a, R.string.vima_preg_imed_07_b, R.string.vima_preg_imed_07_c, R.string.vima_preg_imed_07_d}, 3, R.string.vima_preg_imed_07_explicacion),
        new Pregunta("IMED-08", "instrumental", R.string.vima_preg_imed_08_enunciado,
                new int[]{R.string.vima_preg_imed_08_a, R.string.vima_preg_imed_08_b, R.string.vima_preg_imed_08_c, R.string.vima_preg_imed_08_d}, 0, R.string.vima_preg_imed_08_explicacion),
        new Pregunta("IMED-09", "instrumental", R.string.vima_preg_imed_09_enunciado,
                new int[]{R.string.vima_preg_imed_09_a, R.string.vima_preg_imed_09_b, R.string.vima_preg_imed_09_c, R.string.vima_preg_imed_09_d}, 2, R.string.vima_preg_imed_09_explicacion),
        new Pregunta("IMED-10", "instrumental", R.string.vima_preg_imed_10_enunciado,
                new int[]{R.string.vima_preg_imed_10_a, R.string.vima_preg_imed_10_b, R.string.vima_preg_imed_10_c, R.string.vima_preg_imed_10_d}, 3, R.string.vima_preg_imed_10_explicacion),
        new Pregunta("VOC-01", "vocabulario", R.string.vima_preg_voc_01_enunciado,
                new int[]{R.string.vima_preg_voc_01_a, R.string.vima_preg_voc_01_b, R.string.vima_preg_voc_01_c, R.string.vima_preg_voc_01_d}, 0, R.string.vima_preg_voc_01_explicacion),
        new Pregunta("VOC-02", "vocabulario", R.string.vima_preg_voc_02_enunciado,
                new int[]{R.string.vima_preg_voc_02_a, R.string.vima_preg_voc_02_b, R.string.vima_preg_voc_02_c, R.string.vima_preg_voc_02_d}, 1, R.string.vima_preg_voc_02_explicacion),
        new Pregunta("VOC-03", "vocabulario", R.string.vima_preg_voc_03_enunciado,
                new int[]{R.string.vima_preg_voc_03_a, R.string.vima_preg_voc_03_b, R.string.vima_preg_voc_03_c, R.string.vima_preg_voc_03_d}, 2, R.string.vima_preg_voc_03_explicacion),
        new Pregunta("VOC-04", "vocabulario", R.string.vima_preg_voc_04_enunciado,
                new int[]{R.string.vima_preg_voc_04_a, R.string.vima_preg_voc_04_b, R.string.vima_preg_voc_04_c, R.string.vima_preg_voc_04_d}, 3, R.string.vima_preg_voc_04_explicacion),
        new Pregunta("VOC-05", "vocabulario", R.string.vima_preg_voc_05_enunciado,
                new int[]{R.string.vima_preg_voc_05_a, R.string.vima_preg_voc_05_b, R.string.vima_preg_voc_05_c, R.string.vima_preg_voc_05_d}, 0, R.string.vima_preg_voc_05_explicacion),
        new Pregunta("VOC-06", "vocabulario", R.string.vima_preg_voc_06_enunciado,
                new int[]{R.string.vima_preg_voc_06_a, R.string.vima_preg_voc_06_b, R.string.vima_preg_voc_06_c, R.string.vima_preg_voc_06_d}, 1, R.string.vima_preg_voc_06_explicacion),
        new Pregunta("VOC-07", "vocabulario", R.string.vima_preg_voc_07_enunciado,
                new int[]{R.string.vima_preg_voc_07_a, R.string.vima_preg_voc_07_b, R.string.vima_preg_voc_07_c, R.string.vima_preg_voc_07_d}, 2, R.string.vima_preg_voc_07_explicacion),
        new Pregunta("VOC-08", "vocabulario", R.string.vima_preg_voc_08_enunciado,
                new int[]{R.string.vima_preg_voc_08_a, R.string.vima_preg_voc_08_b, R.string.vima_preg_voc_08_c, R.string.vima_preg_voc_08_d}, 3, R.string.vima_preg_voc_08_explicacion),
        new Pregunta("VOC-09", "vocabulario", R.string.vima_preg_voc_09_enunciado,
                new int[]{R.string.vima_preg_voc_09_a, R.string.vima_preg_voc_09_b, R.string.vima_preg_voc_09_c, R.string.vima_preg_voc_09_d}, 0, R.string.vima_preg_voc_09_explicacion),
        new Pregunta("VOC-10", "vocabulario", R.string.vima_preg_voc_10_enunciado,
                new int[]{R.string.vima_preg_voc_10_a, R.string.vima_preg_voc_10_b, R.string.vima_preg_voc_10_c, R.string.vima_preg_voc_10_d}, 1, R.string.vima_preg_voc_10_explicacion)
    };

    public static Pregunta[] obtenerPreguntas(String grupo) {
        ArrayList<Pregunta> resultado = new ArrayList<>();
        for (Pregunta pregunta : BANCO) {
            if (pregunta.grupo.equals(grupo)) {
                resultado.add(pregunta);
            }
        }
        return resultado.toArray(new Pregunta[resultado.size()]);
    }

    // Selección de 20 preguntas del mismo banco, sin duplicarlas.
    public static Pregunta[] obtenerEvaluacionGeneral() {
        Random aleatorio = new Random();
        Pregunta[] seleccion = new Pregunta[20];
        seleccionar("VIT-", 10, seleccion, 0, aleatorio);
        seleccionar("IMED-", 7, seleccion, 10, aleatorio);
        seleccionar("VOC-", 3, seleccion, 17, aleatorio);

        // Mezclar los tres temas sin modificar el banco original.
        for (int i = seleccion.length - 1; i > 0; i--) {
            int j = aleatorio.nextInt(i + 1);
            Pregunta temporal = seleccion[i];
            seleccion[i] = seleccion[j];
            seleccion[j] = temporal;
        }
        return seleccion;
    }

    private static void seleccionar(String prefijo, int cantidad,
                                    Pregunta[] destino, int inicio, Random aleatorio) {
        ArrayList<Pregunta> disponibles = new ArrayList<>();
        for (Pregunta pregunta : BANCO) {
            if (pregunta.id.startsWith(prefijo)) disponibles.add(pregunta);
        }
        for (int i = 0; i < cantidad; i++) {
            int posicion = aleatorio.nextInt(disponibles.size());
            destino[inicio + i] = disponibles.get(posicion);
            disponibles.remove(posicion);
        }
    }

    // Recuperar exactamente el orden guardado cuando Android recrea la Activity.
    public static Pregunta[] recuperarPreguntas(String[] ids) {
        if (ids == null || ids.length != 20) return new Pregunta[0];
        Pregunta[] recuperadas = new Pregunta[ids.length];
        int vitales = 0, instrumental = 0, vocabulario = 0;
        for (int i = 0; i < ids.length; i++) {
            Pregunta pregunta = buscarPregunta(ids[i]);
            if (pregunta == null) return new Pregunta[0];
            for (int j = 0; j < i; j++) {
                if (recuperadas[j].id.equals(pregunta.id)) return new Pregunta[0];
            }
            recuperadas[i] = pregunta;
            if (pregunta.id.startsWith("VIT-")) vitales++;
            else if (pregunta.id.startsWith("IMED-")) instrumental++;
            else if (pregunta.id.startsWith("VOC-")) vocabulario++;
        }
        if (vitales != 10 || instrumental != 7 || vocabulario != 3) return new Pregunta[0];
        return recuperadas;
    }

    public static Pregunta buscarPregunta(String id) {
        for (Pregunta pregunta : BANCO) {
            if (pregunta.id.equals(id)) return pregunta;
        }
        return null;
    }
}
