package Vehiculo.negocio;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Moto extends Vehiculo{
    private int altura;
    private String encendido;

    public Moto(String marca, String modelo, int anio, Propietario propietario, int altura, String encendido) {
        super(marca, modelo, anio, propietario);
        this.altura = altura;
        this.encendido = encendido;
    }

    public int getAltura() {
        return altura;
    }

    public String getEncendido() {
        return encendido;
    }

    public void setEncendido(String encendido) {
        this.encendido = encendido;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    @Override
    public String toString() {
        return super.toString()+
                "altura: " + altura +
                "\nencendido='" + encendido;
    }

    @Override
    public int matricular(){
        GregorianCalendar g = new GregorianCalendar();
        int anio = g.get(Calendar.YEAR);
        int antiguedad = anio - getAnio();
        int calculo = 250 - antiguedad * 10;
        if (calculo > 10){
            return calculo;
        }else {
            return 10;
        }
    }

}
