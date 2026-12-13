package com.example.vima_educare;

public class Pregunta {
    public final String id, grupo;
    public final int enunciado, correcta, explicacion;
    public final int[] alternativas;

    public Pregunta(String id, String grupo, int enunciado, int[] alternativas,
                    int correcta, int explicacion) {
        this.id = id;
        this.grupo = grupo;
        this.enunciado = enunciado;
        this.alternativas = alternativas;
        this.correcta = correcta;
        this.explicacion = explicacion;
    }
}
