package ar.edu.unlar.prog3.tpcomparablecomparator.exception;

import ar.edu.unlar.prog3.tpcomparablecomparator.dto.ErrorResponse;
import ar.edu.unlar.prog3.tpcomparablecomparator.service.EstudianteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Ejercicio 9: manejo de errores prolijo con @ExceptionHandler.
 *
 * Centraliza la conversión de CriterioOrdenamientoInvalidoException
 * (lanzada por el service) en una respuesta HTTP 400 con un cuerpo
 * JSON descriptivo, sin que el controller necesite saber nada de esto.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CriterioOrdenamientoInvalidoException.class)
    public ResponseEntity<ErrorResponse> handleCriterioInvalido(CriterioOrdenamientoInvalidoException ex) {
        ErrorResponse body = new ErrorResponse(
                "Criterio de ordenamiento no válido",
                ex.getCriterioRecibido(),
                EstudianteService.CRITERIOS_ACEPTADOS
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
}
