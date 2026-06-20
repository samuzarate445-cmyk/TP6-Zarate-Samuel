package ar.edu.unlar.prog3.tpcomparablecomparator.demo;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;

import java.util.Comparator;
import java.util.List;

/**
 * Ejercicio 4: Comparators con lambdas y method references.
 *
 * 1) cantidadMateriasAprobadas ascendente, con lambda explícita e Integer.compare()
 * 2) nombre alfabético, con Comparator.comparing() + method reference
 * 3) edad ascendente, con Comparator.comparing() + method reference
 */
public class Ejercicio4Demo {

    public static void main(String[] args) {

        // 1) Lambda explícita - ordena por cantidadMateriasAprobadas ascendente.
        // Usamos Integer.compare() en vez de la resta (e1.getX() - e2.getX()).
        Comparator<Estudiante> porMateriasAprobadas =
                (e1, e2) -> Integer.compare(e1.getCantidadMateriasAprobadas(), e2.getCantidadMateriasAprobadas());

        List<Estudiante> lista1 = DatosDePrueba.diezEstudiantes();
        lista1.sort(porMateriasAprobadas);
        System.out.println("=== Ordenado por cantidadMateriasAprobadas (ascendente, lambda) ===");
        lista1.forEach(System.out::println);

        // 2) Comparator.comparing() + method reference - orden alfabético por nombre.
        Comparator<Estudiante> porNombre = Comparator.comparing(Estudiante::getNombre);

        List<Estudiante> lista2 = DatosDePrueba.diezEstudiantes();
        lista2.sort(porNombre);
        System.out.println("\n=== Ordenado por nombre (alfabético, method reference) ===");
        lista2.forEach(System.out::println);

        // 3) Comparator.comparing() + method reference - edad ascendente.
        Comparator<Estudiante> porEdad = Comparator.comparing(Estudiante::getEdad);

        List<Estudiante> lista3 = DatosDePrueba.diezEstudiantes();
        lista3.sort(porEdad);
        System.out.println("\n=== Ordenado por edad (ascendente, method reference) ===");
        lista3.forEach(System.out::println);
    }
}
