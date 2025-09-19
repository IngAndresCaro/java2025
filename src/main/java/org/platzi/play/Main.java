package org.platzi.play;

import org.platzi.play.contenido.Pelicula;
import org.platzi.play.plataforma.Plataforma;
import org.platzi.play.plataforma.Usuario;
import org.platzi.play.util.ScannerUtils;

public class Main {
    public static final String APP_NAME = "Platzy Play \uD83E\uDDE0!";
    public static final String VERSION = "1.0.0";

    public static void main(String[] args) {
        Plataforma platzyPlay = new Plataforma(APP_NAME);
        System.out.println(APP_NAME + " v: " + VERSION);

        String nombre = ScannerUtils.capturarTexto("Cual es tu nombre");
        System.out.println("Hola "+ nombre + ", bienvenido a Platzy Play!");

        String nombrePelicula = ScannerUtils.capturarTexto("Nombre de la pelicula que quieres ver");
        System.out.println(nombrePelicula + " es una excelente pelicula!");

        String genero = ScannerUtils.capturarTexto("Cual es tu genero de pelicula favorito");
        System.out.println("Genial! " + nombre + " a mi tambien me gusta el genero " + genero);

        int duracion = ScannerUtils.capturarEntero("Cual es la duracion minima que prefieres para una pelicula");
        System.out.println("Perfecto! " + nombre + " te mostraremos peliculas de "+ duracion + " minutos o mas");

        double calificacion = ScannerUtils.capturarDecimal("Cual es la calificacion minima que prefieres para una pelicula");
        System.out.println("Excelente! " + nombre + " te mostraremos peliculas con calificacion de "+ calificacion + " o mas");

        Pelicula pelicula = new Pelicula(nombrePelicula,  duracion, genero, calificacion);
        Pelicula pelicula2 = new Pelicula("nombre",  130, "genero", 4.4);

        System.out.println(pelicula.obtenerFichaTecnica());

        Usuario usuario = new Usuario(nombre, "juan@gmail.com");
        usuario.ver(pelicula);

        System.out.println(pelicula.obtenerFichaTecnica());

        System.out.println(usuario.fechaDeRegistro);

        platzyPlay.agregarPelicula(pelicula);
        platzyPlay.agregarPelicula(pelicula2);

        System.out.println("Cantidad de peliculas " + platzyPlay.getContenido().size());
        platzyPlay.mostrarContenido();
    }
}