package ar.edu.unlar.prog3.tpcomparablecomparator.demo;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Ejercicio 6: el anti-patrón de la resta.
 *
 * Demuestra, con dos estudiantes de edades Integer.MAX_VALUE y -1, que
 * el "truco de la resta" produce un orden incorrecto por overflow,
 * mientras que Integer.compare() funciona correctamente.
 *
 * El test JUnit equivalente está en:
 * src/test/java/.../demo/RestaTramposaTest.java
 */
public class Ejercicio6Demo {

    public static void main(String[] args) {

        // ❌ INCORRECTO: comparator con el truco de la resta
        Comparator<Estudiante> restaTramposa =
                (e1, e2) -> e1.getEdad() - e2.getEdad();

        // ✅ CORRECTO: comparator con Integer.compare()
        Comparator<Estudiante> comparacionCorrecta =
                (e1, e2) -> Integer.compare(e1.getEdad(), e2.getEdad());

        Estudiante extremoMax = new Estudiante("LU-2024-998", "Estudiante Edad Máxima", 8.0, Integer.MAX_VALUE, 10);
        Estudiante extremoMin = new Estudiante("LU-2024-999", "Estudiante Edad Negativa", 8.0, -1, 10);

        List<Estudiante> listaConResta = new ArrayList<>(List.of(extremoMax, extremoMin));
        listaConResta.sort(restaTramposa);

        System.out.println("=== Con el truco de la resta (e1.getEdad() - e2.getEdad()) ===");
        System.out.println("Edades: " + Integer.MAX_VALUE + " y -1");
        listaConResta.forEach(System.out::println);
        System.out.println("-> Resultado INCORRECTO: " + Integer.MAX_VALUE +
                " debería ir DESPUÉS de -1 (orden ascendente), pero el overflow rompe el orden.");
        System.out.println("   En este caso, " + Integer.MAX_VALUE + " - (-1) desborda el rango de int " +
                "y produce un número negativo, haciendo que el comparator devuelva un signo incorrecto.");

        List<Estudiante> listaCorrecta = new ArrayList<>(List.of(extremoMax, extremoMin));
        listaCorrecta.sort(comparacionCorrecta);

        System.out.println("\n=== Con Integer.compare() ===");
        listaCorrecta.forEach(System.out::println);
        System.out.println("-> Resultado CORRECTO: -1 va primero, " + Integer.MAX_VALUE + " va segundo.");
    }
}
