package com.example.vima_educare;

public class RegistroEvaluacion {
    public final long id;
    public final String nombre, tipo, fecha;
    public final int total, aciertos;

    public RegistroEvaluacion(long id, String nombre, String tipo, String fecha,
                              int total, int aciertos) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.fecha = fecha;
        this.total = total;
        this.aciertos = aciertos;
    }

    public int obtenerPorcentaje() {
        return total > 0 ? Math.round(aciertos * 100f / total) : 0;
    }

    public boolean esGeneral() {
        return "general".equals(tipo);
    }

    // La base de datos guarda la fecha como yyyy-MM-dd HH:mm:ss.
    public String obtenerFechaVisible() {
        if (fecha == null || fecha.length() < 19) return fecha == null ? "" : fecha;
        return fecha.substring(8, 10) + "/" + fecha.substring(5, 7) + "/"
                + fecha.substring(0, 4) + " · " + fecha.substring(11, 19);
    }
}
