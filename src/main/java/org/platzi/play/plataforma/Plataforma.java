package org.platzi.play.plataforma;

import org.platzi.play.contenido.Pelicula;

import java.util.List;

public class Plataforma {
    private String nombre;
    private List<Pelicula> contenido;

    public Plataforma(String nombre) {
        this.nombre = nombre;
        this.contenido = new java.util.ArrayList<>();
    }

    public void mostrarContenido(){
        for (Pelicula pelicula: contenido) {
            System.out.println(pelicula.getTitulo());
        }
    }

    public void agregarPelicula(Pelicula pelicula){
        this.contenido.add(pelicula);
    }

    public void eliminarPelicula(Pelicula pelicula){
        this.contenido.remove(pelicula);
    }

    public String getNombre() {
        return nombre;
    }

    public List<Pelicula> getContenido() {
        return contenido;
    }
}
