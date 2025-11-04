package org.ciaf;

import java.util.*;
import java.util.stream.*;
/*Explicación:

        .filter() selecciona solo los números pares.

        .mapToInt() transforma los elementos a enteros.

        .sum() es una operación terminal que suma todo.*/
public class StreamExample3 {
    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6);

        int suma = numeros.stream()
                .filter(n -> n % 2 == 0) // Filtrar pares
                .mapToInt(n -> n * n)    // Elevar al cuadrado
                .sum();                  // Sumar los resultados

        System.out.println("Suma de cuadrados de pares: " + suma);
    }
}
