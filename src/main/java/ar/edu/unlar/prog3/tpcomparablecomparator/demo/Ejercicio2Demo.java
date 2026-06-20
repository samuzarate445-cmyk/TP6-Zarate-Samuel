package ar.edu.unlar.prog3.tpcomparablecomparator.demo;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Ejercicio 2: ahora que Estudiante implementa Comparable<Estudiante>,
 * Collections.sort(lista) compila y ordena por el orden natural:
 * promedio descendente.
 */
public class Ejercicio2Demo {

    public static void main(String[] args) {
        List<Estudiante> estudiantes = new ArrayList<>();
        estudiantes.add(new Estudiante("LU-2024-001", "Martín Quiroga", 8.5, 22, 18));
        estudiantes.add(new Estudiante("LU-2024-002", "Valeria Díaz", 8.5, 20, 15));
        estudiantes.add(new Estudiante("LU-2024-003", "Facundo Castro", 7.2, 24, 22));
        estudiantes.add(new Estudiante("LU-2024-004", "Camila Torres", 9.1, 21, 24));
        estudiantes.add(new Estudiante("LU-2024-005", "Lucas González", 9.1, 23, 24));

        System.out.println("Antes de ordenar:");
        estudiantes.forEach(System.out::println);

        Collections.sort(estudiantes); // ahora compila: usa el orden natural (compareTo)

        System.out.println("\nDespués de ordenar (orden natural = promedio descendente):");
        estudiantes.forEach(System.out::println);
    }
}
