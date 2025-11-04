package org.ciaf;

import java.util.*;
import java.util.stream.Collectors;

/*
 Explicación:

        .stream() → convierte la lista en un flujo de datos.

        .filter(...) → filtra los elementos según una condición.

        .collect(...) → convierte el resultado de nuevo en una lista.*/

public class StreamExample1 {
    public static void main(String[] args) {
        List<String> nombres = Arrays.asList("Ana", "Pedro", "Andrés", "Sofía", "Antonio");

        // Filtrar los nombres que comienzan con 'A'
        List<String> nombresConA = nombres.stream()
                .filter(nombre -> nombre.startsWith("A"))
                .collect(Collectors.toList());

        System.out.println("Nombres que comienzan con A: " + nombresConA);
    }
}
