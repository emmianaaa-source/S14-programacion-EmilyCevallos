package Persona;

public class Profesor extends Persona{
    private String especialidad;

    public Profesor(String rut, String nombre, String especialidad) {
        super(rut, nombre);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
