package org.ciaf;

import java.util.*;
import java.util.stream.Collectors;
/*Explicación:

        .sorted() ordena el stream.

        .limit(n) toma los primeros n elementos.*/




public class StreamExample4 {
    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(10, 3, 7, 1, 5, 9);

        List<Integer> top3 = numeros.stream()
                .sorted()         // Ordenar ascendente
                .limit(3)         // Tomar los primeros 3
                .collect(Collectors.toList());

        System.out.println("Los 3 números más pequeños: " + top3);
    }
}
