package com.example.vima_educare;

public class Instrumento {
    public final int id, categoria, foto, nombre, breve, definicion, finalidad, cuidado;

    public Instrumento(int id, int categoria, int foto, int nombre, int breve,
                       int definicion, int finalidad, int cuidado) {
        this.id = id;
        this.categoria = categoria;
        this.foto = foto;
        this.nombre = nombre;
        this.breve = breve;
        this.definicion = definicion;
        this.finalidad = finalidad;
        this.cuidado = cuidado;
    }
}
