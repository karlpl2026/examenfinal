package com.example.examenfinal_appmovil_karlaperez;

public class Visita {
    private String fecha;
    private String descripcion;

    // Constructor
    public Visita(String fecha, String descripcion) {
        this.fecha = fecha;
        this.descripcion = descripcion;
    }

    // Getters (para obtener los datos)
    public String getFecha() {
        return fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    // Método para mostrar la visita en la lista
    @Override
    public String toString() {
        return fecha + " - " + descripcion;
    }
}