package cl.duoc.colegio.model;

import java.time.LocalDate;

public abstract class Curso {
    private String codigo, nombre, estado;
    private LocalDate fechaInicio, fechaTermino;
    private int cantidadAlumnos;
    private Profesor profesorJefe;

    public Curso() {
    }

    public Curso(String codigo, String nombre, String estado, LocalDate fechaInicio, LocalDate fechaTermino, int cantidadAlumnos, Profesor profesorJefe) {
        setCodigo(codigo);
        setNombre(nombre);
        setEstado(estado);
        setFechaInicio(fechaInicio);
        setFechaTermino(fechaTermino);
        setCantidadAlumnos(cantidadAlumnos);
        this.profesorJefe = profesorJefe;
    }

    public Profesor getProfesorJefe() {
        return profesorJefe;
    }

    public void setProfesorJefe(Profesor profesorJefe) {
        this.profesorJefe = profesorJefe;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if(codigo.isBlank()){
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }else{
            this.codigo = codigo;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre.trim().isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }else{
            this.nombre = nombre;
        }
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if(estado.equals("Semestre 1") || estado.equals("Semestre 2") || estado.equals("Vacaciones")){
            this.estado = estado;
        }else{
            throw new IllegalArgumentException("El estado debe ser uno de los siguientes: Semestre 1, Semestre 2, Vacaciones.");
        }
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaTermino() {
        return fechaTermino;
    }

    public void setFechaTermino(LocalDate fechaTermino) {
        this.fechaTermino = fechaTermino;
    }

    public int getCantidadAlumnos() {
        return cantidadAlumnos;
    }

    public void setCantidadAlumnos(int cantidadAlumnos) {
        if(cantidadAlumnos<5 || cantidadAlumnos>45){
            throw new IllegalArgumentException("La cantidad de alumnos debe estar entre 5 y 45.");
        }else{
            this.cantidadAlumnos = cantidadAlumnos;
        }
    }

    @Override
    public String toString() {
        return "Curso{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", estado='" + estado + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", fechaTermino=" + fechaTermino +
                ", cantidadAlumnos=" + cantidadAlumnos +
                '}';
    }

    public abstract int calcularPresupuestoMensual();
}
