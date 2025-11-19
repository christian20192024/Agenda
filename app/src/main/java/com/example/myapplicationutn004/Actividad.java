package com.example.myapplicationutn004;

public class Actividad {
    private int id;
    private String fecha;
    private String titulo;
    private String descripcion;
    private String lugar;
    private String estado; // Guarda el nombre del estado (e.g., "Pendiente")

    // Constructor vacío (necesario para algunas operaciones de base de datos)
    public Actividad() {}

    // Constructor completo
    public Actividad(int id, String fecha, String titulo, String descripcion, String lugar, String estado) {
        this.id = id;
        this.fecha = fecha;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.lugar = lugar;
        this.estado = estado;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getLugar() { return lugar; }
    public void setLugar(String lugar) { this.lugar = lugar; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}