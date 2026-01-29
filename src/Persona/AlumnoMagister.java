package Persona;

public class AlumnoMagister extends Alumno{
    private String tesis;

    public AlumnoMagister(String rut, String nombre, String universidad, String tesis) {
        super(rut, nombre, universidad);
        this.tesis = tesis;
    }

    public String getTesis() {
        return tesis;
    }

    public void setTesis(String tesis) {
        this.tesis = tesis;
    }
}
