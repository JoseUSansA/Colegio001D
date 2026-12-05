package cl.duoc.colegio.model;

import java.time.LocalDate;

public class Especialidad extends Curso implements Planificable{
    private String especialidad;
    private int asignaturasPropias;

    public Especialidad() {
    }

    public Especialidad(String codigo, String nombre, String estado, LocalDate fechaInicio, LocalDate fechaTermino, int cantidadAlumnos, String especialidad, int asignaturasPropias) {
        super(codigo, nombre, estado, fechaInicio, fechaTermino, cantidadAlumnos);
        this.especialidad = especialidad;
        this.asignaturasPropias = asignaturasPropias;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getAsignaturasPropias() {
        return asignaturasPropias;
    }

    public void setAsignaturasPropias(int asignaturasPropias) {
        this.asignaturasPropias = asignaturasPropias;
    }

    @Override
    public String toString() {
        return "Especialidad{" +
                super.toString() +
                "especialidad='" + especialidad + '\'' +
                ", asignaturasPropias=" + asignaturasPropias +
                '}';
    }

    @Override
    public int calcularPresupuestoMensual() {
        return 180_000 + (25_000 * this.asignaturasPropias) + (5_000 * this.getCantidadAlumnos());
    }

    @Override
    public int calcularHorasSemanales() {
        return 0;
    }
}
