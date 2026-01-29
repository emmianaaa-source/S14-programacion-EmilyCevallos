package Persona;

public class AlumnoPregrado extends Alumno{
    private String carrera;

    public AlumnoPregrado(String rut, String nombre, String universidad, String carrera) {
        super(rut, nombre, universidad);
        this.carrera = carrera;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
}
