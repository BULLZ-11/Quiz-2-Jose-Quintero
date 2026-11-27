package com.unichat.quizapijosequintero;

public class Pelicula {

    private String titulo;
    private String imagen;
    private String fecha;
    private double puntuacion;

    public Pelicula(String titulo, String imagen, String fecha, double puntuacion) {

        this.titulo = titulo;
        this.imagen = imagen;
        this.fecha = fecha;
        this.puntuacion = puntuacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getImagen() {
        return imagen;
    }

    public String getFecha() {
        return fecha;
    }

    public double getPuntuacion() {
        return puntuacion;
    }
}
