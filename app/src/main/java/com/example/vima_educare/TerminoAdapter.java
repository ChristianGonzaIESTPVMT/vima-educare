package com.example.vima_educare;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;

public class TerminoAdapter extends BaseAdapter {
    private final Context contexto;
    private final ArrayList<Termino> terminos;

    public TerminoAdapter(Context contexto, ArrayList<Termino> terminos) {
        this.contexto = contexto;
        this.terminos = terminos;
    }

    @Override
    public int getCount() { return terminos.size(); }

    @Override
    public Termino getItem(int position) { return terminos.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(contexto).inflate(R.layout.item_termino, parent, false);
        }
        Termino termino = getItem(position);
        TextView nombre = convertView.findViewById(R.id.texto_nombre_termino);
        TextView abreviatura = convertView.findViewById(R.id.texto_abreviatura_termino);
        TextView definicion = convertView.findViewById(R.id.texto_definicion_termino);
        TextView letra = convertView.findViewById(R.id.texto_letra_termino);
        View separador = convertView.findViewById(R.id.separador_termino);

        nombre.setText(termino.nombre);
        abreviatura.setText(termino.abreviatura);
        abreviatura.setVisibility(termino.abreviatura.isEmpty() ? View.GONE : View.VISIBLE);
        definicion.setText(termino.definicion);

        // Mostrar la inicial únicamente cuando empieza un grupo nuevo.
        String inicial = DatosDiccionario.normalizar(termino.nombre).substring(0, 1);
        boolean nuevaLetra = position == 0;
        if (position > 0) {
            String anterior = DatosDiccionario.normalizar(getItem(position - 1).nombre).substring(0, 1);
            nuevaLetra = !inicial.equals(anterior);
        }
        letra.setText(inicial.toUpperCase(Locale.ROOT));
        separador.setVisibility(nuevaLetra ? View.VISIBLE : View.GONE);
        return convertView;
    }
}
