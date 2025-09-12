package org.platzi.play;

import org.platzi.play.contenido.Pelicula;
import org.platzi.play.plataforma.Usuario;
import org.platzi.play.util.ScannerUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {
    public static final String APP_NAME = "Platzy Play \uD83E\uDDE0!";
    public static final String VERSION = "1.0.0";

    public static void main(String[] args) {
        System.out.println(APP_NAME + " v: " + VERSION);

        String nombre = ScannerUtils.capturarTexto("Cual es tu nombre");
        System.out.println("Hola "+ nombre + ", bienvenido a Platzy Play!");

        String genero = ScannerUtils.capturarTexto("Cual es tu genero de pelicula favorito");
        System.out.println("Genial! " + nombre + " a mi tambien me gusta el genero " + genero);

        int duracion = ScannerUtils.capturarEntero("Cual es la duracion minima que prefieres para una pelicula");
        System.out.println("Perfecto! " + nombre + " te mostraremos peliculas de "+ duracion + " minutos o mas");

        double calificacion = ScannerUtils.capturarDecimal("Cual es la calificacion minima que prefieres para una pelicula");
        System.out.println("Excelente! " + nombre + " te mostraremos peliculas con calificacion de "+ calificacion + " o mas");

        Pelicula pelicula = new Pelicula();
        pelicula.titulo = "El señor de los anillos";
        pelicula.fechaEstreno = LocalDate.of(2010, 10 , 15);
        pelicula.genero = "Fantasia";
        pelicula.calificar(4.7);
        pelicula.duracion = 120;

        System.out.println(pelicula.obtenerFichaTecnica());

        Usuario usuario = new Usuario();
        usuario.nombre = "Juan";
        usuario.fechaDeRegistro = LocalDateTime.of(2025, 12, 24, 17, 15,14);

        usuario.ver(pelicula);

        System.out.println(pelicula.obtenerFichaTecnica());
        System.out.println(usuario.fechaDeRegistro);


    }
}