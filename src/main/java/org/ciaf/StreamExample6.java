package org.ciaf;

import java.util.*;
import java.util.stream.*;
/*Explicación:

        Collectors.groupingBy() agrupa los elementos por una clave (en este caso, la letra inicial).*/


public class StreamExample6 {
    public static void main(String[] args) {
        List<String> nombres = Arrays.asList("Ana", "Pedro", "Andrés", "Paula", "Pablo");

        Map<Character, List<String>> agrupados = nombres.stream()
                .collect(Collectors.groupingBy(nombre -> nombre.charAt(0)));

        System.out.println("Nombres agrupados por inicial: " + agrupados);
    }
}
