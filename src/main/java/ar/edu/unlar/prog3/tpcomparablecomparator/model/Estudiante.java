package ar.edu.unlar.prog3.tpcomparablecomparator.model;

import java.util.Objects;

/**
 * Entidad de dominio que representa a un estudiante.
 *
 * Ejercicio 2: Estudiante implementa Comparable<Estudiante> para definir
 * su ORDEN NATURAL. Elegimos que el orden natural sea por "promedio"
 * descendente (de mayor a menor mérito académico), ya que es el criterio
 * más representativo de la entidad en un contexto académico
 * (ver justificación completa en RESPUESTAS.md - Pregunta 2).
 */
public class Estudiante implements Comparable<Estudiante> {

    private String legajo;
    private String nombre;
    private double promedio;
    private int edad;
    private int cantidadMateriasAprobadas;

    public Estudiante() {
    }

    public Estudiante(String legajo, String nombre, double promedio, int edad, int cantidadMateriasAprobadas) {
        this.legajo = legajo;
        this.nombre = nombre;
        this.promedio = promedio;
        this.edad = edad;
        this.cantidadMateriasAprobadas = cantidadMateriasAprobadas;
    }

    public String getLegajo() {
        return legajo;
    }

    public void setLegajo(String legajo) {
        this.legajo = legajo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getCantidadMateriasAprobadas() {
        return cantidadMateriasAprobadas;
    }

    public void setCantidadMateriasAprobadas(int cantidadMateriasAprobadas) {
        this.cantidadMateriasAprobadas = cantidadMateriasAprobadas;
    }

    /**
     * Orden natural: por promedio DESCENDENTE (mayor mérito académico primero).
     *
     * Usamos Double.compare() en lugar de la resta directa (promedio - o.promedio)
     * para evitar el anti-patrón de la resta (ver Ejercicio 6 y Pregunta 4 en
     * RESPUESTAS.md). Notar que invertimos el orden de los operandos
     * (o.promedio, this.promedio) para que el resultado sea descendente.
     */
    @Override
    public int compareTo(Estudiante o) {
        return Double.compare(o.promedio, this.promedio);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Estudiante)) return false;
        Estudiante that = (Estudiante) o;
        return Objects.equals(legajo, that.legajo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(legajo);
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "legajo='" + legajo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", promedio=" + promedio +
                ", edad=" + edad +
                ", cantidadMateriasAprobadas=" + cantidadMateriasAprobadas +
                '}';
    }
}
