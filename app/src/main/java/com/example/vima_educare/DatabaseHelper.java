package com.example.vima_educare;

import android.content.Context;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "vima_educare.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String sqlEvaluaciones = "CREATE TABLE evaluaciones (" +
                "id_evaluacion INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT NOT NULL, " +
                "tipo TEXT NOT NULL, " +
                "total_preguntas INTEGER NOT NULL, " +
                "correctas INTEGER NOT NULL, " +
                "fecha_hora DATETIME)";

        db.execSQL(sqlEvaluaciones);

        String sqlRespuestas = "CREATE TABLE respuestas_evaluacion (" +
                "id_respuesta INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_evaluacion INTEGER NOT NULL, " +
                "id_pregunta TEXT NOT NULL, " +
                "respuesta_usuario TEXT NOT NULL, " +
                "respuesta_correcta TEXT NOT NULL)";

        db.execSQL(sqlRespuestas);

        String sqlProgreso = "CREATE TABLE progreso_lecciones (" +
                "id_progreso INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_leccion TEXT NOT NULL)";

        db.execSQL(sqlProgreso);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Sin cambios de version por ahora.
    }

    // =====================================
    // FECHA Y HORA
    // =====================================

    private String obtenerFechaHoraActual() {

        SimpleDateFormat formato = new SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss",
                Locale.getDefault()
        );

        return formato.format(new Date());
    }

    // =====================================
    // INSERTAR EVALUACIONES
    // =====================================

    public long insertarEvaluacion(
            String nombre,
            String tipo,
            int totalPreguntas,
            int correctas
    ) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues valores = new ContentValues();

        valores.put("nombre", nombre);
        valores.put("tipo", tipo);
        valores.put("total_preguntas", totalPreguntas);
        valores.put("correctas", correctas);
        valores.put("fecha_hora", obtenerFechaHoraActual());

        return db.insert("evaluaciones", null, valores);
    }

    // =====================================
    // INSERTAR RESPUESTAS
    // =====================================

    public boolean insertarRespuesta(
            long idEvaluacion,
            String idPregunta,
            String respuestaUsuario,
            String respuestaCorrecta
    ) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues valores = new ContentValues();

        valores.put("id_evaluacion", idEvaluacion);
        valores.put("id_pregunta", idPregunta);
        valores.put("respuesta_usuario", respuestaUsuario);
        valores.put("respuesta_correcta", respuestaCorrecta);

        long resultado = db.insert(
                "respuestas_evaluacion",
                null,
                valores
        );

        return resultado != -1;
    }

    // =====================================
    // CONSULTAR HISTORIAL
    // =====================================

    public Cursor consultarHistorial() {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM evaluaciones " +
                        "ORDER BY fecha_hora DESC, id_evaluacion DESC",
                null
        );
    }

    // =====================================
    // CONSULTAR UNA EVALUACION
    // =====================================

    public Cursor consultarEvaluacion(long idEvaluacion) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM evaluaciones WHERE id_evaluacion = ?",
                new String[]{String.valueOf(idEvaluacion)}
        );
    }

    // =====================================
    // CONSULTAR RESPUESTAS
    // =====================================

    public Cursor consultarRespuestas(long idEvaluacion) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM respuestas_evaluacion " +
                        "WHERE id_evaluacion = ? " +
                        "ORDER BY id_respuesta ASC",
                new String[]{String.valueOf(idEvaluacion)}
        );
    }

    // =====================================
    // CONSULTAR TODO EL PROGRESO
    // =====================================

    public Cursor consultarProgreso() {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM progreso_lecciones",
                null
        );
    }

    // =====================================
    // CONSULTAR UNA LECCION
    // =====================================

    public Cursor consultarLeccion(String idLeccion) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM progreso_lecciones " +
                        "WHERE id_leccion = ?",
                new String[]{idLeccion}
        );
    }

    // =====================================
    // INSERTAR PROGRESO
    // =====================================

    public boolean insertarProgreso(String idLeccion) {

        Cursor cursor = consultarLeccion(idLeccion);

        boolean existe = cursor.moveToFirst();

        cursor.close();

        if (existe) {
            return false;
        }

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues valores = new ContentValues();

        valores.put("id_leccion", idLeccion);

        long resultado = db.insert(
                "progreso_lecciones",
                null,
                valores
        );

        return resultado != -1;
    }
}
