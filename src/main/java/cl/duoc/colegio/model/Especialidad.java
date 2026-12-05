package cl.duoc.colegio.model;

import java.time.LocalDate;

public class Especialidad extends Curso implements Planificable{
    private String especialidad;
    private int asignaturasPropias;

    public Especialidad() {
    }

    public Especialidad(String codigo, String nombre, String estado, LocalDate fechaInicio, LocalDate fechaTermino, int cantidadAlumnos, Profesor profesorJefe, String especialidad, int asignaturasPropias) {
        super(codigo, nombre, estado, fechaInicio, fechaTermino, cantidadAlumnos, profesorJefe);
        setEspecialidad(especialidad);
        setAsignaturasPropias(asignaturasPropias);
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        if(especialidad.isBlank()){
            throw new IllegalArgumentException("La especialidad no puede estar vacía.");
        }else{
            this.especialidad = especialidad;
        }
    }

    public int getAsignaturasPropias() {
        return asignaturasPropias;
    }

    public void setAsignaturasPropias(int asignaturasPropias) {
        if(asignaturasPropias>=1 && asignaturasPropias<=7){
            this.asignaturasPropias = asignaturasPropias;
        }else{
            throw new IllegalArgumentException("Las asignaturas propias por especialidad son entre 1 y 7.");
        }
    }

    public String getTipo(){
        return "Especialidad";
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
