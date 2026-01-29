package Proveedor.Modelo;

import java.util.ArrayList;
import java.util.List;

public abstract class Proveedor {
    private String nombre;
    private String pais;
    private List<Contrato> contrato;

    public Proveedor(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
        this.contrato = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
    }

    public List<Contrato> getContrato() {
        return contrato;
    }

    public void agregarContrato(double precio, int duracion){
        Contrato c = new Contrato(precio, duracion);
        contrato.add(c);
    }

    public abstract String obtenerTipo();

    @Override
    public String toString(){
        return "\nProveedor \nTipo: " + obtenerTipo() + "\nNombre: "
                + nombre + "\nPais: " + pais;
    }

}
