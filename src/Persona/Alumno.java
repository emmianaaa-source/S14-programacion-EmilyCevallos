package Persona;

public class Alumno extends Persona{
    private String universidad;

    public Alumno(String rut, String nombre, String universidad) {
        super(rut, nombre);
        this.universidad = universidad;
    }

    public String getUniversidad() {
        return universidad;
    }

    public void setUniversidad(String universidad) {
        this.universidad = universidad;
    }
}
