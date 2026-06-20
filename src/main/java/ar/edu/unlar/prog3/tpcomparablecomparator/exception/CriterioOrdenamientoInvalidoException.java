package ar.edu.unlar.prog3.tpcomparablecomparator.exception;

/**
 * Se lanza cuando el cliente solicita un "sortBy" que no existe
 * en el mapa de estrategias del EstudianteService.
 */
public class CriterioOrdenamientoInvalidoException extends RuntimeException {

    private final String criterioRecibido;

    public CriterioOrdenamientoInvalidoException(String criterioRecibido) {
        super("Criterio de ordenamiento no válido: " + criterioRecibido);
        this.criterioRecibido = criterioRecibido;
    }

    public String getCriterioRecibido() {
        return criterioRecibido;
    }
}
