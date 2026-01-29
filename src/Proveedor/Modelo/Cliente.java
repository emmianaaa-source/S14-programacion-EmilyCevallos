package Proveedor.Modelo;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nombre;
    private List<Proveedor> proveedorContratado;

    public Cliente(String nombre) {
        this.nombre = nombre;
        this.proveedorContratado = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void contratarProveedor(Proveedor p) {
        proveedorContratado.add(p);
        System.out.println("Proveedor " + p.getNombre() + " contratado");
    }

    public boolean proveedorTipo(String tipoBuscado) {
        for (Proveedor p : proveedorContratado) {
            if (p.obtenerTipo().equalsIgnoreCase(tipoBuscado)) {
                return true;
            }
        }
        return false;
    }

    public String listarContratos() {
        if (proveedorContratado.isEmpty()) {
            return "no hay proveedores contratados";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\n===Contratos activos de ").append(nombre).append(" ===\n");

        for (Proveedor p:proveedorContratado) {
            for (Contrato c:p.getContrato()) {
                if (c.activo()) {
                    sb.append(p.getNombre()).append(p.obtenerTipo()+"\n")
                            .append(c.toString()).append("\n");
                }
            }
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "\nEmpresa: " + nombre + "\nProveedores: " + proveedorContratado.size();
    }
}

