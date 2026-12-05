package cl.duoc.colegio.model;

import java.time.LocalDate;

public class Humanista extends Curso implements Planificable{
    private int ensayosPaes;
    private boolean esDiurno;

    public Humanista() {
    }

    public Humanista(String codigo, String nombre, String estado, LocalDate fechaInicio, LocalDate fechaTermino, int cantidadAlumnos, Profesor profesorJefe, int ensayosPaes, boolean esDiurno) {
        super(codigo, nombre, estado, fechaInicio, fechaTermino, cantidadAlumnos, profesorJefe);
        setEnsayosPaes(ensayosPaes);
        this.esDiurno = esDiurno;
    }

    public int getEnsayosPaes() {
        return ensayosPaes;
    }

    public void setEnsayosPaes(int ensayosPaes) {
        if(ensayosPaes<1 || ensayosPaes>10){
            throw new IllegalArgumentException("La cantidad de ensayos PAES permitida es entre 1 y 10.");
        }else{
            this.ensayosPaes = ensayosPaes;
        }
    }

    public boolean isEsDiurno() {
        return esDiurno;
    }

    public void setEsDiurno(boolean esDiurno) {
        this.esDiurno = esDiurno;
    }

    public String getTipo(){
        return "Humanista";
    }

    @Override
    public String toString() {
        return "Humanista{" +
                super.toString() +
                "ensayosPaes=" + ensayosPaes +
                ", esDiurno=" + esDiurno +
                '}';
    }

    @Override
    public int calcularPresupuestoMensual() {
        int costo = 120_000;
        if(this.esDiurno){
            costo += 30_000;
        }
        return costo + 25_000*this.ensayosPaes;
    }

    @Override
    public int calcularHorasSemanales() {
        return 0;
    }
}
