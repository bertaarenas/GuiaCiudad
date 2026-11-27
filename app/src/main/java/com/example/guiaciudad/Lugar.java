package com.example.guiaciudad;
public class Lugar {
    private String nombre;
    private String descripcion;
    private String direccion;
    private String telefono;
    private String web;
    private double latitud;
    private double longitud;
    private int foto;
    public Lugar(String nombre, String descripcion, String direccion, String telefono, String web, double latitud, double longitud, int foto) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.direccion = direccion;
        this.telefono = telefono;
        this.web = web;
        this.latitud = latitud;
        this.longitud = longitud;
        this.foto = foto;
    }
    public String getNombre() {return nombre;}
    public String getDescripcion() {return descripcion;}
    public String getDireccion() {return direccion;}
    public String getTelefono() {return telefono;}
    public String getWeb() {return web;}
    public double getLatitud() {return latitud;}
    public double getLongitud() {return longitud;}
    public int getFoto() {return foto;}
}