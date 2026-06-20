package ar.edu.unlar.prog3.tpcomparablecomparator.demo;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;

import java.util.Comparator;
import java.util.List;

/**
 * Ejercicio 5: criterios compuestos y orden inverso.
 *
 * 1) promedio descendente, desempatando por nombre ascendente (thenComparing)
 * 2) el mismo comparator de promedio, pero ascendente, usando reversed()
 *    (sin reescribir la lógica)
 * 3) cantidadMateriasAprobadas descendente, desempatando por nombre ascendente
 */
public class Ejercicio5Demo {

    public static void main(String[] args) {

        // 1) promedio descendente + nombre ascendente como desempate
        Comparator<Estudiante> porPromedioDescYNombreAsc =
                Comparator.comparing(Estudiante::getPromedio).reversed()
                        .thenComparing(Estudiante::getNombre);

        List<Estudiante> lista1 = DatosDePrueba.diezEstudiantes();
        lista1.sort(porPromedioDescYNombreAsc);
        System.out.println("=== promedio DESC, desempate por nombre ASC ===");
        System.out.println("(Camila Torres y Lucas González empatan en 9.1 -> se desempata por nombre)");
        lista1.forEach(System.out::println);

        // 2) El mismo comparator de promedio, pero ascendente, vía reversed().
        // No reescribimos la lógica de comparación: simplemente invertimos el
        // comparator ya armado en el punto 1.
        Comparator<Estudiante> porPromedioAsc = porPromedioDescYNombreAsc.reversed();

        List<Estudiante> lista2 = DatosDePrueba.diezEstudiantes();
        lista2.sort(porPromedioAsc);
        System.out.println("\n=== promedio ASC (obtenido con .reversed(), sin reescribir lógica) ===");
        lista2.forEach(System.out::println);

        // 3) cantidadMateriasAprobadas descendente + nombre ascendente como desempate
        Comparator<Estudiante> porMateriasDescYNombreAsc =
                Comparator.comparing(Estudiante::getCantidadMateriasAprobadas).reversed()
                        .thenComparing(Estudiante::getNombre);

        List<Estudiante> lista3 = DatosDePrueba.diezEstudiantes();
        lista3.sort(porMateriasDescYNombreAsc);
        System.out.println("\n=== cantidadMateriasAprobadas DESC, desempate por nombre ASC ===");
        System.out.println("(Camila Torres y Lucas González empatan en 24 materias -> se desempata por nombre)");
        lista3.forEach(System.out::println);
    }
}
