package com.unichat.quizapijosequintero;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.List;

public class PeliculaAdapter extends
        RecyclerView.Adapter<PeliculaAdapter.ViewHolder> {

    private List<Pelicula> listaPeliculas;

    public PeliculaAdapter(List<Pelicula> listaPeliculas) {
        this.listaPeliculas = listaPeliculas;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pelicula, parent, false);

        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder, int position) {

        Pelicula pelicula = listaPeliculas.get(position);

        holder.txtTitulo.setText(pelicula.getTitulo());

        holder.txtFecha.setText(
                "Estreno: " + pelicula.getFecha());

        holder.txtPuntuacion.setText(
                "⭐ " + pelicula.getPuntuacion());

        Picasso.get()
                .load(pelicula.getImagen())
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_report_image)
                .into(holder.imgPelicula);
    }

    @Override
    public int getItemCount() {
        return listaPeliculas.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgPelicula;
        TextView txtTitulo;
        TextView txtFecha;
        TextView txtPuntuacion;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgPelicula = itemView.findViewById(R.id.imgPelicula);
            txtTitulo = itemView.findViewById(R.id.txtTitulo);
            txtFecha = itemView.findViewById(R.id.txtFecha);
            txtPuntuacion = itemView.findViewById(R.id.txtPuntuacion);
        }
    }
}
