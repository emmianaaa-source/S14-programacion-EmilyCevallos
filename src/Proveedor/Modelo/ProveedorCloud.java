package Proveedor.Modelo;

public class ProveedorCloud extends Proveedor{

    public ProveedorCloud(String nombre, String pais) {
        super(nombre, pais);
    }

    public String obtenerTipo(){
        return "Cloud";
    }
}
