package Proveedor.Modelo;

public class ProveedorSaaS extends Proveedor{

    public ProveedorSaaS(String nombre, String pais) {
        super(nombre, pais);
    }

    public String obtenerTipo(){
        return "SaaS";
    }
}
