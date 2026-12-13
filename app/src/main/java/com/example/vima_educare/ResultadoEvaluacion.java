package com.example.vima_educare;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;

public class ResultadoEvaluacion {
    public static final String EXTRA_ID = "id_evaluacion";
    public final long id;
    public final String nombre, tipo;
    public final int total, aciertos;
    public final Pregunta[] preguntas;
    public final String[] elegidas, correctas;
    public final String idCuestionario;

    private ResultadoEvaluacion(long id, String nombre, String tipo, int total, int aciertos,
                                Pregunta[] preguntas, String[] elegidas, String[] correctas,
                                String idCuestionario) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.total = total;
        this.aciertos = aciertos;
        this.preguntas = preguntas;
        this.elegidas = elegidas;
        this.correctas = correctas;
        this.idCuestionario = idCuestionario;
    }

    // Recuperar el intento y las respuestas que se guardaron en SQLite.
    public static ResultadoEvaluacion cargar(Context contexto, long id) {
        if (id <= 0) return null;
        DatabaseHelper bd = new DatabaseHelper(contexto);
        try (Cursor evaluacion = bd.consultarEvaluacion(id)) {
            if (!evaluacion.moveToFirst()) return null;
            String nombre = evaluacion.getString(evaluacion.getColumnIndexOrThrow("nombre"));
            String tipo = evaluacion.getString(evaluacion.getColumnIndexOrThrow("tipo"));
            int total = evaluacion.getInt(evaluacion.getColumnIndexOrThrow("total_preguntas"));
            int aciertos = evaluacion.getInt(evaluacion.getColumnIndexOrThrow("correctas"));
            if (!datosValidos(tipo, total, aciertos)) return null;

            try (Cursor respuestas = bd.consultarRespuestas(id)) {
                if (respuestas.getCount() != total) return null;
                return leerRespuestas(id, nombre, tipo, total, aciertos, respuestas);
            }
        } catch (SQLiteException | IllegalArgumentException error) {
            return null;
        } finally {
            bd.close();
        }
    }

    private static boolean datosValidos(String tipo, int total, int aciertos) {
        if (aciertos < 0 || aciertos > total) return false;
        if ("general".equals(tipo)) return total == 20;
        if ("tematico".equals(tipo)) return total == 5 || total == 10;
        return false;
    }

    private static ResultadoEvaluacion leerRespuestas(long id, String nombre, String tipo,
                                                      int total, int aciertos, Cursor cursor) {
        Pregunta[] preguntas = new Pregunta[total];
        String[] elegidas = new String[total];
        String[] correctas = new String[total];
        boolean general = "general".equals(tipo);
        String grupo = null;
        int i = 0, aciertosLeidos = 0;
        int vitales = 0, instrumental = 0, vocabulario = 0;

        while (cursor.moveToNext()) {
            if (i >= total) return null;
            String idPregunta = cursor.getString(cursor.getColumnIndexOrThrow("id_pregunta"));
            Pregunta pregunta = DatosPreguntas.buscarPregunta(idPregunta);
            if (pregunta == null || estaRepetida(preguntas, i, idPregunta)) return null;

            String elegida = cursor.getString(cursor.getColumnIndexOrThrow("respuesta_usuario"));
            String correcta = cursor.getString(cursor.getColumnIndexOrThrow("respuesta_correcta"));
            if (!letraValida(elegida) || !letraValida(correcta)) return null;

            if (grupo == null) grupo = pregunta.grupo;
            if (!general && !grupo.equals(pregunta.grupo)) return null;
            if (pregunta.id.startsWith("VIT-")) vitales++;
            else if (pregunta.id.startsWith("IMED-")) instrumental++;
            else if (pregunta.id.startsWith("VOC-")) vocabulario++;

            // El puntaje histórico depende de la clave guardada, no de la clave actual.
            if (elegida.equals(correcta)) aciertosLeidos++;
            preguntas[i] = pregunta;
            elegidas[i] = elegida;
            correctas[i] = correcta;
            i++;
        }

        if (i != total || aciertosLeidos != aciertos) return null;
        if (general) {
            if (vitales != 10 || instrumental != 7 || vocabulario != 3) return null;
        } else if (total == 5) {
            if (vitales != 5) return null;
        } else if (instrumental != 10) {
            return null;
        }
        String idCuestionario = general ? CuestionarioActivity.ID_GENERAL : grupo;
        return new ResultadoEvaluacion(id, nombre, tipo, total, aciertos, preguntas,
                elegidas, correctas, idCuestionario);
    }

    private static boolean letraValida(String letra) {
        return "A".equals(letra) || "B".equals(letra) || "C".equals(letra) || "D".equals(letra);
    }

    private static boolean estaRepetida(Pregunta[] preguntas, int cantidad, String id) {
        for (int i = 0; i < cantidad; i++) {
            if (preguntas[i].id.equals(id)) return true;
        }
        return false;
    }
}
