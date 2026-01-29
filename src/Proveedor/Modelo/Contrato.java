package Proveedor.Modelo;

public class Contrato {
    private double precio;
    private int duracionMeses;

    public Contrato(double precio, int duracionMeses) {
        this.precio = precio;
        this.duracionMeses = duracionMeses;
    }

    public double getPrecio() {
        return precio;
    }

    public int getDuracionMeses() {
        return duracionMeses;
    }

    public boolean activo(){
        return duracionMeses > 0;
    }

    @Override
    public String toString(){
        return "\nContrato: \nPrecio: " + precio + "\nDuracion del contrato: "
                + duracionMeses;
    }
}
