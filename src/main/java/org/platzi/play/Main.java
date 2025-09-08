package org.platzi.play;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("PLATZY PLAY \uD83E\uDDE0! ");

        Scanner  scanner = new Scanner(System.in);
        System.out.println("Cual es tu nombre?");
        String nombre = scanner.nextLine();
        System.out.println("Hola "+ nombre + ", esto es platzy play!");

        System.out.println(nombre + " Cuantos años tienes?");
        int edad = scanner.nextInt();

        System.out.println(nombre + " puedes ver contenido " + edad);

    }
}