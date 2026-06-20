package ar.edu.unlar.prog3.tpcomparablecomparator.controller;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import ar.edu.unlar.prog3.tpcomparablecomparator.repository.EstudianteRepository;
import ar.edu.unlar.prog3.tpcomparablecomparator.service.EstudianteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Ejercicio 7: endpoint REST de estudiantes ordenados.
 *
 * GET /api/estudiantes?sortBy=promedio&order=asc
 *
 * El controller NO contiene lógica de selección de comparators: solo
 * recibe los parámetros, los delega al EstudianteService (que aplica el
 * patrón Strategy) y devuelve el resultado. Toda la responsabilidad de
 * "qué comparator usar" vive en el service (Ejercicio 8).
 */
@RestController
public class EstudianteController {

    private final EstudianteRepository estudianteRepository;
    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteRepository estudianteRepository,
                                 EstudianteService estudianteService) {
        this.estudianteRepository = estudianteRepository;
        this.estudianteService = estudianteService;
    }

    @GetMapping("/api/estudiantes")
    public List<Estudiante> listarEstudiantes(
            @RequestParam(name = "sortBy", defaultValue = "promedio") String sortBy,
            @RequestParam(name = "order", defaultValue = "asc") String order) {

        List<Estudiante> estudiantes = estudianteRepository.findAll();
        return estudianteService.ordenar(estudiantes, sortBy, order);
    }
}
