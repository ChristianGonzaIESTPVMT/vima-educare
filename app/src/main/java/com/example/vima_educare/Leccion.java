package com.example.vima_educare;

public class Leccion {
    public final String id;
    public final int titulo;
    public final int descripcion;
    public final int foto;

    public Leccion(String id, int titulo, int descripcion, int foto) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.foto = foto;
    }
}
