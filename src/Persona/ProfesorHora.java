package Persona;

public class ProfesorHora extends Profesor{
    private String Horas;

    public ProfesorHora(String rut, String nombre, String especialidad, String horas) {
        super(rut, nombre, especialidad);
        Horas = horas;
    }

    public String getHoras() {
        return Horas;
    }

    public void setHoras(String horas) {
        Horas = horas;
    }
}
