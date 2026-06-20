package ar.edu.unlar.prog3.tpcomparablecomparator.service;

import ar.edu.unlar.prog3.tpcomparablecomparator.exception.CriterioOrdenamientoInvalidoException;
import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/**
 * Ejercicio 8: Service con patrón Strategy.
 *
 * En lugar de un switch o una cadena de if-else para elegir el comparator
 * según "sortBy", usamos un Map<String, Comparator<Estudiante>> donde cada
 * entrada es una ESTRATEGIA DE COMPARACIÓN concreta. Elegir la estrategia se
 * reduce a una búsqueda en el mapa (estudianteComparators.get(sortBy)),
 * delegando el comportamiento de comparar a un objeto distinto según el
 * caso, que es la esencia del polimorfismo (ver Pregunta 5 en RESPUESTAS.md).
 *
 * Todos los comparators usan Comparator.comparing() + method references,
 * y por defecto desempatan por "legajo" para que el orden sea predecible
 * ante empates (criterio de aceptación del Ejercicio 7).
 */
@Service
public class EstudianteService {

    public static final List<String> CRITERIOS_ACEPTADOS =
            List.of("promedio", "edad", "nombre", "materiasAprobadas", "legajo");

    // IMPORTANTE: estos comparators NO incluyen el desempate por legajo todavía.
    // Si lo incluyéramos acá y después aplicáramos .reversed() en ordenar(),
    // el .reversed() invertiría TODA la cadena (incluido el desempate), y un
    // empate en "desc" terminaría desempatado por legajo DESCENDENTE, que no
    // es lo que queremos: el legajo debe ser siempre un tie-breaker ascendente
    // y predecible, sin importar la dirección del criterio principal.
    private final Map<String, Comparator<Estudiante>> estudianteComparators = Map.of(
            "promedio", Comparator.comparing(Estudiante::getPromedio),
            "edad", Comparator.comparing(Estudiante::getEdad),
            "nombre", Comparator.comparing(Estudiante::getNombre),
            "materiasAprobadas", Comparator.comparing(Estudiante::getCantidadMateriasAprobadas),
            "legajo", Comparator.comparing(Estudiante::getLegajo)
    );

    /**
     * Ordena la lista recibida según el criterio "sortBy" y la dirección "order".
     *
     * @param lista  lista de estudiantes a ordenar (se ordena y devuelve la misma referencia)
     * @param sortBy clave del comparator a usar (debe existir en estudianteComparators)
     * @param order  "asc" o "desc" (cualquier otro valor se trata como "asc")
     * @return la lista ordenada
     * @throws CriterioOrdenamientoInvalidoException si sortBy no es un criterio soportado
     */
    public List<Estudiante> ordenar(List<Estudiante> lista, String sortBy, String order) {
        Comparator<Estudiante> comparatorPrincipal = estudianteComparators.get(sortBy);

        if (comparatorPrincipal == null) {
            throw new CriterioOrdenamientoInvalidoException(sortBy);
        }

        if ("desc".equalsIgnoreCase(order)) {
            comparatorPrincipal = comparatorPrincipal.reversed();
        }

        // El tie-breaker por legajo se agrega DESPUÉS del reversed(), siempre
        // ascendente, para que el desempate sea predecible en ambas direcciones.
        Comparator<Estudiante> comparatorFinal = comparatorPrincipal
                .thenComparing(Estudiante::getLegajo);

        List<Estudiante> resultado = new ArrayList<>(lista);
        resultado.sort(comparatorFinal);
        return resultado;
    }
}
