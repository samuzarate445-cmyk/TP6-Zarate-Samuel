package ar.edu.unlar.prog3.tpcomparablecomparator.demo;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * Ejercicio 6: verifica con JUnit 5 que el "truco de la resta" produce un
 * orden incorrecto por overflow de enteros, y que Integer.compare() lo
 * resuelve correctamente.
 */
class RestaTramposaTest {

    private final Estudiante edadMaxima = new Estudiante("LU-2024-998", "Estudiante Edad Máxima", 8.0, Integer.MAX_VALUE, 10);
    private final Estudiante edadNegativa = new Estudiante("LU-2024-999", "Estudiante Edad Negativa", 8.0, -1, 10);

    @Test
    void laRestaTramposaProduceUnOrdenIncorrecto() {
        Comparator<Estudiante> restaTramposa =
                (e1, e2) -> e1.getEdad() - e2.getEdad();

        List<Estudiante> lista = new ArrayList<>(List.of(edadMaxima, edadNegativa));
        lista.sort(restaTramposa);

        // El orden ascendente correcto sería [edadNegativa, edadMaxima] (-1 antes que MAX_VALUE).
        // Por el overflow, la resta tramposa lo deja al revés: este assert
        // documenta el comportamiento INCORRECTO observado, no el deseado.
        assertNotEquals(List.of(edadNegativa, edadMaxima), lista,
                "Se esperaba que la resta tramposa produjera un orden incorrecto por overflow");
        assertEquals(List.of(edadMaxima, edadNegativa), lista,
                "La resta tramposa deja el orden invertido respecto del esperado, evidenciando el overflow");
    }

    @Test
    void integerCompareProduceElOrdenCorrecto() {
        Comparator<Estudiante> comparacionCorrecta =
                (e1, e2) -> Integer.compare(e1.getEdad(), e2.getEdad());

        List<Estudiante> lista = new ArrayList<>(List.of(edadMaxima, edadNegativa));
        lista.sort(comparacionCorrecta);

        assertEquals(List.of(edadNegativa, edadMaxima), lista,
                "Integer.compare() debe ordenar -1 antes que Integer.MAX_VALUE");
    }
}
