package ar.edu.unlar.prog3.tpcomparablecomparator.demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Ejercicio 1: El error que dispara todo.
 *
 * Creamos una lista de EstudianteSinOrden (un POJO que NO implementa
 * ninguna interfaz de ordenamiento) e intentamos ordenarla con
 * Collections.sort(lista). Java no compila esa línea.
 *
 * IMPORTANTE: la línea problemática está comentada más abajo a propósito,
 * para que el resto del proyecto pueda compilar. Si la descomentás, vas a
 * obtener el siguiente error de COMPILACIÓN (no de ejecución):
 *
 * error: no suitable method found for sort(List<EstudianteSinOrden>)
 *         Collections.sort(estudiantes);
 *                    ^
 *     method Collections.<T>sort(List<T>) is not applicable
 *       (inferred type does not conform to upper bound(s)
 *         inferred: EstudianteSinOrden
 *         upper bound(s): Comparable<? super EstudianteSinOrden>,Object)
 *     method Collections.<T>sort(List<T>,Comparator<? super T>) is not applicable
 *       (actual and formal argument lists differ in length)
 * 1 error
 *
 * El compilador busca un método sort() aplicable. La sobrecarga de un solo
 * argumento exige que el tipo contenido en la lista sea Comparable<? super T>,
 * y EstudianteSinOrden no lo es. La otra sobrecarga (con Comparator) no
 * aplica porque no le pasamos ese segundo argumento. Conclusión: Java no
 * tiene ninguna noción de "orden" para esta clase, así que se niega a
 * compilar antes de arriesgarse a fallar en tiempo de ejecución.
 *
 * Ver respuesta completa a la Pregunta 1 en RESPUESTAS.md.
 */
public class Ejercicio1Demo {

    public static void main(String[] args) {
        List<EstudianteSinOrden> estudiantes = new ArrayList<>();
        estudiantes.add(new EstudianteSinOrden("LU-2024-001", "Martín Quiroga", 8.5, 22, 18));
        estudiantes.add(new EstudianteSinOrden("LU-2024-002", "Valeria Díaz", 8.5, 20, 15));
        estudiantes.add(new EstudianteSinOrden("LU-2024-003", "Facundo Castro", 7.2, 24, 22));
        estudiantes.add(new EstudianteSinOrden("LU-2024-004", "Camila Torres", 9.1, 21, 24));
        estudiantes.add(new EstudianteSinOrden("LU-2024-005", "Lucas González", 9.1, 23, 24));

        System.out.println("Lista sin ordenar:");
        estudiantes.forEach(System.out::println);

        // ❌ DESCOMENTAR LA LÍNEA SIGUIENTE PRODUCE EL ERROR DE COMPILACIÓN
        // DOCUMENTADO ARRIBA, PORQUE EstudianteSinOrden NO IMPLEMENTA Comparable.
        // Collections.sort(estudiantes);

        System.out.println("\nPara ver el error de compilación, descomentá la línea " +
                "'Collections.sort(estudiantes);' de este archivo y volvé a compilar.");
    }
}
