package Proveedor.Modelo;

public class ProveedorPasarelasPago extends Proveedor{

    public ProveedorPasarelasPago(String nombre, String pais) {
        super(nombre, pais);
    }

    public String obtenerTipo(){
        return "Pasarela de pagos";
    }
}
