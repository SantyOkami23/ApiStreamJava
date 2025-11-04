package org.ciaf;

import java.util.*;
import java.util.stream.*;
/*Explicación:

        .anyMatch() verifica si algún elemento cumple la condición.

        .findFirst() devuelve el primer elemento que cumple.

        .Optional evita errores NullPointerException.*/

public class StreamExample5 {
    public static void main(String[] args) {
        List<String> frutas = Arrays.asList("Manzana", "Pera", "Mango", "Melón");

        boolean hayMango = frutas.stream()
                .anyMatch(f -> f.equals("Mango"));

        Optional<String> primera = frutas.stream()
                .filter(f -> f.startsWith("M"))
                .findFirst();

        System.out.println("¿Hay Mango? " + hayMango);
        System.out.println("Primera fruta con M: " + primera.orElse("Ninguna"));
    }
}
