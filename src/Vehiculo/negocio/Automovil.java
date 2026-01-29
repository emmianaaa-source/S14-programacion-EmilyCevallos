package Vehiculo.negocio;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Automovil extends Vehiculo{
    private String tipoautomovil;
    private String traccion;

    public Automovil(String marca, String modelo, int anio, Propietario propietario, String tipoautomovil, String traccion) {
        super(marca, modelo, anio, propietario);
        this.tipoautomovil = tipoautomovil;
        this.traccion = traccion;
    }

    public String getTipoautomovil() {
        return tipoautomovil;
    }

    public String getTraccion() {
        return traccion;
    }

    public void setTipoautomovil(String tipoautomovil) {
        this.tipoautomovil = tipoautomovil;
    }

    public void setTraccion(String traccion) {
        this.traccion = traccion;
    }

    @Override
    public String toString() {
        return super.toString() + //llama ala to string del papà
                "tipo: " + tipoautomovil +
                "\ntraccion: " + traccion;
    }

    @Override
    public int matricular(){
        GregorianCalendar g = new GregorianCalendar();
        int anio = g.get(Calendar.YEAR);
        int antiguedad = anio - getAnio();
        int calculo = 400 - antiguedad * 20;
        if (calculo > 20){
            return calculo;
        }else {
            return 20;
        }
    }
}

