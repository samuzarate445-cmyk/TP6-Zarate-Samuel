package ar.edu.unlar.prog3.tpcomparablecomparator.repository;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Repositorio en memoria (no usamos base de datos en este TP).
 * Carga 10 estudiantes con empates intencionales en "promedio" y "edad"
 * para poder verificar el efecto de thenComparing() como desempate.
 */
@Repository
public class EstudianteRepository {

    private final List<Estudiante> estudiantes = new ArrayList<>();

    @PostConstruct
    public void init() {
        estudiantes.add(new Estudiante("LU-2024-001", "Martín Quiroga", 8.5, 22, 18));
        estudiantes.add(new Estudiante("LU-2024-002", "Valeria Díaz", 8.5, 20, 15));     // empata promedio con 001
        estudiantes.add(new Estudiante("LU-2024-003", "Facundo Castro", 7.2, 24, 22));
        estudiantes.add(new Estudiante("LU-2024-004", "Camila Torres", 9.1, 21, 24));
        estudiantes.add(new Estudiante("LU-2024-005", "Lucas González", 9.1, 23, 24));   // empata promedio y materias con 004
        estudiantes.add(new Estudiante("LU-2024-006", "Agustina López", 6.8, 19, 10));
        estudiantes.add(new Estudiante("LU-2024-007", "Nahuel Herrera", 7.5, 22, 14));   // empata edad con 001
        estudiantes.add(new Estudiante("LU-2024-008", "Florencia Ríos", 8.9, 25, 20));
        estudiantes.add(new Estudiante("LU-2024-009", "Tomás Sosa", 6.5, 20, 12));       // empata edad con 002
        estudiantes.add(new Estudiante("LU-2024-010", "Lucía Fernández", 7.8, 21, 16));  // empata edad con 004
    }

    /**
     * Devuelve una COPIA de la lista para que quien la reciba pueda
     * ordenarla (list.sort()) sin afectar el estado interno del repositorio.
     */
    public List<Estudiante> findAll() {
        return new ArrayList<>(estudiantes);
    }
}
