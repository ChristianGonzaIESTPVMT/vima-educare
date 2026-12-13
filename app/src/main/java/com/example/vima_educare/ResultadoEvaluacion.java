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

    public static ResultadoEvaluacion cargar(Context contexto, long id) {
        if (id <= 0) return null;
        DatabaseHelper bd = new DatabaseHelper(contexto);
        Cursor evaluacion = null, respuestas = null;
        try {
            evaluacion = bd.consultarEvaluacion(id);
            if (!evaluacion.moveToFirst()) return null;
            String nombre = evaluacion.getString(evaluacion.getColumnIndexOrThrow("nombre"));
            String tipo = evaluacion.getString(evaluacion.getColumnIndexOrThrow("tipo"));
            int total = evaluacion.getInt(evaluacion.getColumnIndexOrThrow("total_preguntas"));
            int aciertos = evaluacion.getInt(evaluacion.getColumnIndexOrThrow("correctas"));
            boolean general = "general".equals(tipo);
            if ((!general && !"tematico".equals(tipo)) ||
                    (general ? total != 20 : total != 5 && total != 10) ||
                    aciertos < 0 || aciertos > total) return null;
            respuestas = bd.consultarRespuestas(id);
            if (respuestas.getCount() != total) return null;
            Pregunta[] preguntas = new Pregunta[total];
            String[] elegidas = new String[total], correctas = new String[total];
            String[] letras = {"A", "B", "C", "D"};
            String grupo = null;
            int i = 0, aciertosLeidos = 0, vitales = 0, instrumental = 0, vocabulario = 0;
            while (respuestas.moveToNext()) {
                String idPregunta = respuestas.getString(respuestas.getColumnIndexOrThrow("id_pregunta"));
                Pregunta pregunta = DatosPreguntas.buscarPregunta(idPregunta);
                if (pregunta == null) return null;
                for (int anterior = 0; anterior < i; anterior++) {
                    if (preguntas[anterior].id.equals(pregunta.id)) return null;
                }
                String elegida = respuestas.getString(respuestas.getColumnIndexOrThrow("respuesta_usuario"));
                String correcta = respuestas.getString(respuestas.getColumnIndexOrThrow("respuesta_correcta"));
                boolean letraValida = false;
                for (String letra : letras) if (letra.equals(elegida)) letraValida = true;
                if (!letraValida || !letras[pregunta.correcta].equals(correcta)) return null;
                if (grupo == null) grupo = pregunta.grupo;
                if (!general && !grupo.equals(pregunta.grupo)) return null;
                if (pregunta.id.startsWith("VIT-")) vitales++;
                else if (pregunta.id.startsWith("IMED-")) instrumental++;
                else if (pregunta.id.startsWith("VOC-")) vocabulario++;
                if (correcta.equals(elegida)) aciertosLeidos++;
                preguntas[i] = pregunta;
                elegidas[i] = elegida;
                correctas[i] = correcta;
                i++;
            }
            if (i != total || aciertosLeidos != aciertos) return null;
            if (general && (vitales != 10 || instrumental != 7 || vocabulario != 3)) return null;
            if (!general && !((total == 5 && vitales == 5) || (total == 10 && instrumental == 10))) return null;
            return new ResultadoEvaluacion(id, nombre, tipo, total, aciertos, preguntas,
                    elegidas, correctas, general ? CuestionarioActivity.ID_GENERAL : grupo);
        } catch (SQLiteException | IllegalArgumentException e) {
            return null;
        } finally {
            if (respuestas != null) respuestas.close();
            if (evaluacion != null) evaluacion.close();
            bd.close();
        }
    }
}
