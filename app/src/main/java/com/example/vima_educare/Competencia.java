package com.example.vima_educare;

public class Competencia {
    public final String nombre, descripcion, capacidades, aplicacion, unidades, recordar;
    public final int icono;

    public Competencia(String nombre, String descripcion, String capacidades, String aplicacion,
                       String unidades, String recordar, int icono) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.capacidades = capacidades;
        this.aplicacion = aplicacion;
        this.unidades = unidades;
        this.recordar = recordar;
        this.icono = icono;
    }
}
