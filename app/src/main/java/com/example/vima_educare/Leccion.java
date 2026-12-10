package com.example.vima_educare;

public class Leccion {
    public final String id;
    public final int titulo, descripcion, foto;
    public final String objetivo;
    public final String[][] secciones;
    public final String fuentes;

    public Leccion(String id, int titulo, int descripcion, int foto,
                   String objetivo, String[][] secciones, String fuentes) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.foto = foto;
        this.objetivo = objetivo;
        this.secciones = secciones;
        this.fuentes = fuentes;
    }
}
