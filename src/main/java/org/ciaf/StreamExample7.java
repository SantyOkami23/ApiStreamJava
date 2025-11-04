package org.ciaf;

import java.util.*;
import java.util.stream.Collectors;

public class StreamExample7 {
    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(1, 2, 2, 3, 4, 4, 5);

        List<Integer> unicos = numeros.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Sin duplicados: " + unicos);
    }
}
