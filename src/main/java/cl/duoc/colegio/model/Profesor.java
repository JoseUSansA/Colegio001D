package cl.duoc.colegio.model;

public class Profesor {
    private String rut, nombre, telefono, especialidad;

    public Profesor() {
    }

    public Profesor(String rut, String nombre, String telefono, String especialidad) {
        setRut(rut);
        setNombre(nombre);
        setTelefono(telefono);
        setEspecialidad(especialidad);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if(rut.isBlank()){
            throw new IllegalArgumentException("El rut no puede estar vacío.");
        }else if(rut.trim().length()!=10){
            throw new IllegalArgumentException("Formato de rut incorrecto (ej: 12345678-9.");
        }else{
            this.rut = rut;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }else{
            this.nombre = nombre;
        }
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if(telefono.trim().length()!=9 || !telefono.startsWith("9")){
            throw new IllegalArgumentException("El teléfono es inválido (ej: 912345678).");
        }else if(telefono.isBlank()){
            throw new IllegalArgumentException("El teléfono no puede estar vacío.");
        }else{
            this.telefono = telefono;
        }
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

    @Override
    public String toString() {
        return "Profesor{" +
                "rut='" + rut + '\'' +
                ", nombre='" + nombre + '\'' +
                ", telefono='" + telefono + '\'' +
                ", especialidad='" + especialidad + '\'' +
                '}';
    }
}
