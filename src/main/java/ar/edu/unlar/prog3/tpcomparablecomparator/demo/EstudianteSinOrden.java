package ar.edu.unlar.prog3.tpcomparablecomparator.demo;

/**
 * NOTA: esta clase existe únicamente para el Ejercicio 1.
 *
 * Es una copia "sin Comparable" de Estudiante, a propósito, para poder
 * reproducir el error de compilación que Java arroja cuando intentamos
 * ordenar con Collections.sort() una lista de objetos que no implementan
 * Comparable. La clase Estudiante "real" del dominio (en el paquete
 * model) ya implementa Comparable desde el Ejercicio 2 en adelante, por
 * lo que no serviría para mostrar este error específico.
 */
public class EstudianteSinOrden {

    private String legajo;
    private String nombre;
    private double promedio;
    private int edad;
    private int cantidadMateriasAprobadas;

    public EstudianteSinOrden() {
    }

    public EstudianteSinOrden(String legajo, String nombre, double promedio, int edad, int cantidadMateriasAprobadas) {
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

    @Override
    public String toString() {
        return "EstudianteSinOrden{" +
                "legajo='" + legajo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", promedio=" + promedio +
                ", edad=" + edad +
                ", cantidadMateriasAprobadas=" + cantidadMateriasAprobadas +
                '}';
    }
}
