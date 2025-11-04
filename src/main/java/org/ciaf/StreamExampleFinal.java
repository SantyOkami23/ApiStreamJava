package org.ciaf;

import java.util.*;
import java.util.stream.*;

public class StreamExampleFinal {
    public static void main(String[] args) {
        List<String> nombres = Arrays.asList("Ana", "Pedro", "Andrés", "Sofía", "Antonio", "Pablo");

        nombres.stream()
                .filter(n -> n.startsWith("A"))   // Nombres que inician con A
                .map(String::toUpperCase)         // Convertir a mayúsculas
                .sorted()                         // Ordenar alfabéticamente
                .distinct()                       // Quitar duplicados
                .forEach(System.out::println);    // Imprimir cada uno
    }
}
