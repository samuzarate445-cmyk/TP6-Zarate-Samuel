# TP — Comparable, Comparator y polimorfismo en acción

Programación III — UNLaR — 2026

## Cómo ejecutar la aplicación Spring Boot

```bash
mvn spring-boot:run
```

La API queda disponible en `http://localhost:8080`.

Ejemplos:

```
GET http://localhost:8080/api/estudiantes
GET http://localhost:8080/api/estudiantes?sortBy=promedio&order=asc
GET http://localhost:8080/api/estudiantes?sortBy=edad&order=desc
GET http://localhost:8080/api/estudiantes?sortBy=nombre&order=asc
GET http://localhost:8080/api/estudiantes?sortBy=colorFavorito   -> HTTP 400
```

## Cómo ejecutar los "main" de cada ejercicio (Partes 1, 2 y 3)

Cada ejercicio conceptual (sin Spring) tiene su propia clase con `main` en el
paquete `ar.edu.unlar.prog3.tpcomparablecomparator.demo`:

| Clase | Ejercicio |
|---|---|
| `Ejercicio1Demo` | El error de compilación sin Comparable |
| `Ejercicio2Demo` | Orden natural con Comparable |
| `Ejercicio4Demo` | Comparators con lambda y method references |
| `Ejercicio5Demo` | `thenComparing()` y `reversed()` |
| `Ejercicio6Demo` | Anti-patrón de la resta vs `Integer.compare()` |

Se pueden ejecutar desde el IDE (botón "Run" sobre el método `main`) o por
línea de comandos, por ejemplo:

```bash
mvn compile exec:java -Dexec.mainClass="ar.edu.unlar.prog3.tpcomparablecomparator.demo.Ejercicio2Demo"
```

(o simplemente corriéndolos desde el IDE, que es más simple si no tenés el
plugin `exec` configurado).

## Cómo ejecutar los tests

```bash
mvn test
```

Incluye:
- `RestaTramposaTest`: demuestra el overflow del Ejercicio 6.
- `EstudianteServiceTest`: tests parametrizados del Ejercicio 10 (Opción B).

## Estructura del proyecto

```
src/main/java/ar/edu/unlar/prog3/tpcomparablecomparator/
 ├── TpComparableComparatorApplication.java
 ├── model/Estudiante.java
 ├── repository/EstudianteRepository.java
 ├── service/EstudianteService.java
 ├── controller/EstudianteController.java
 ├── exception/CriterioOrdenamientoInvalidoException.java
 ├── exception/GlobalExceptionHandler.java
 ├── dto/ErrorResponse.java
 └── demo/  (clases con "main" de los ejercicios 1, 2, 4, 5 y 6)

src/test/java/ar/edu/unlar/prog3/tpcomparablecomparator/
 ├── demo/RestaTramposaTest.java
 └── service/EstudianteServiceTest.java
```

Las respuestas a las preguntas conceptuales están en [`RESPUESTAS.md`](./RESPUESTAS.md).
