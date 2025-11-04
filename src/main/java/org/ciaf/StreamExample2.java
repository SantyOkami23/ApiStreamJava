package org.ciaf;

import java.util.*;
import java.util.stream.Collectors;


/* Explicación:

     map() transforma cada elemento del stream.
     Aquí usamos una referencia a método (String::toUpperCase).

  */
public class StreamExample2 {
    public static void main(String[] args) {
        List<String> nombres = Arrays.asList("ana", "pedro", "sofia");

        // Convertir todos los nombres a mayúsculas
        List<String> nombresMayus = nombres.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println("Nombres en mayúsculas: " + nombresMayus);
    }
}
