package Vehiculo.negocio;

public class Propietario {
    private String cedula;
    private String nombre;
    private String telefono;

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;

    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Propietario(String cedula, String nombre, String telefono) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return
                "cedula:" + cedula +
                        "\nnombre: " + nombre +
                        "\ntelefono: " + telefono;
    }
}
