package ar.edu.unlar.prog3.tpcomparablecomparator.service;

import ar.edu.unlar.prog3.tpcomparablecomparator.demo.DatosDePrueba;
import ar.edu.unlar.prog3.tpcomparablecomparator.exception.CriterioOrdenamientoInvalidoException;
import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Ejercicio 10 (opcional) - Opción B: tests parametrizados con JUnit 5.
 *
 * Verifica, para distintas combinaciones de sortBy/order, que
 * EstudianteService.ordenar() devuelve la lista en el orden esperado.
 */
class EstudianteServiceTest {

    private final EstudianteService service = new EstudianteService();

    @ParameterizedTest(name = "sortBy={0}, order={1} -> primer legajo esperado={2}, último legajo esperado={3}")
    @CsvSource({
            // promedio ascendente: el más bajo es Tomás Sosa (6.5), el más alto Camila/Lucas (9.1, desempatan por legajo)
            "promedio, asc, LU-2024-009, LU-2024-005",
            // promedio descendente: empieza en 9.1 (desempatado por legajo: 004 antes de 005), termina en 6.5
            "promedio, desc, LU-2024-004, LU-2024-009",
            // edad ascendente: la más joven es Agustina López (19), la mayor Florencia Ríos (25)
            "edad, asc, LU-2024-006, LU-2024-008",
            // materiasAprobadas descendente: el máximo es 24 (empatan 004 y 005, gana 004 por legajo)
            "materiasAprobadas, desc, LU-2024-004, LU-2024-006",
            // legajo ascendente: orden alfabético/numérico directo de legajo
            "legajo, asc, LU-2024-001, LU-2024-010"
    })
    void ordenaCorrectamenteSegunCriterioYDireccion(String sortBy, String order,
                                                     String legajoEsperadoPrimero,
                                                     String legajoEsperadoUltimo) {
        List<Estudiante> resultado = service.ordenar(DatosDePrueba.diezEstudiantes(), sortBy, order);

        assertEquals(10, resultado.size());
        assertEquals(legajoEsperadoPrimero, resultado.get(0).getLegajo());
        assertEquals(legajoEsperadoUltimo, resultado.get(resultado.size() - 1).getLegajo());
    }

    @Test
    void lanzaExcepcionSiElCriterioNoExiste() {
        assertThrows(CriterioOrdenamientoInvalidoException.class,
                () -> service.ordenar(DatosDePrueba.diezEstudiantes(), "colorFavorito", "asc"));
    }

    @Test
    void desempataPorLegajoCuandoHayEmpateDePromedio() {
        List<Estudiante> resultado = service.ordenar(DatosDePrueba.diezEstudiantes(), "promedio", "desc");

        // Camila Torres (004) y Lucas González (005) empatan en 9.1; 004 debe ir antes que 005.
        List<String> legajosOrdenados = resultado.stream()
                .map(Estudiante::getLegajo)
                .collect(Collectors.toList());

        int indice004 = legajosOrdenados.indexOf("LU-2024-004");
        int indice005 = legajosOrdenados.indexOf("LU-2024-005");

        assertTrue(indice004 < indice005,
                "Ante empate de promedio, LU-2024-004 debe desempatar antes que LU-2024-005 por legajo");
    }
}
