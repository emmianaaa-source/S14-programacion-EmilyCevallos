package Proveedor.Util;

import Proveedor.Modelo.*;

import java.util.ArrayList;
import java.util.List;

public class Util {
    private List<Proveedor> proveedores;
    private List<Cliente> clientes;

    public Util() {
        this.proveedores = new ArrayList<>();
        this.clientes = new ArrayList<>();
    }

    public void registrarProveedor(String nombre, String pais, int tipo) {
        Proveedor p = null;
        switch (tipo) {
            case 1:
                p = new ProveedorCloud(nombre, pais);
                break;
            case 2:
                p = new ProveedorSaaS(nombre, pais);
                break;
            case 3:
                p = new ProveedorPasarelasPago(nombre, pais);
                break;
            default:
                System.out.println("tipo no valido...");
                return;
        }

        if (p != null) {
            proveedores.add(p);
            System.out.println("Proveedor registrado: " + p.obtenerTipo());
        }
    }

    public Proveedor buscarProveedor(String nombre) {
        for (Proveedor p:proveedores) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    public void agregarContratoProveedor(String nombreProv, double precio, int duracion) {
        Proveedor p = buscarProveedor(nombreProv);
        if (p != null) {
            p.agregarContrato(precio, duracion);
            System.out.println("Contrato agregado al proveedor " + p.getNombre());
        } else {
            System.out.println("El proveedor " + nombreProv + " no existe");
        }
    }

    public void registrarCliente(String nombre) {
        if (buscarCliente(nombre) == null) {
            clientes.add(new Cliente(nombre));
            System.out.println("Cliente registrado");
        } else {
            System.out.println("cliente ya existe");
        }
    }

    public Cliente buscarCliente(String nombre) {
        for (Cliente c :clientes) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    public void clienteContrataProveedor(String nombreCliente, String nombreProveedor) {
        Cliente c = buscarCliente(nombreCliente);
        Proveedor p = buscarProveedor(nombreProveedor);

        if (c != null && p != null) {
            c.contratarProveedor(p);
        } else {
            System.out.println("Cliente o Proveedor no existe");
        }
    }

    public void verificarTipoCliente(String nombreCliente, String tipoBuscado) {
        Cliente c = buscarCliente(nombreCliente);
        if (c != null) {
            boolean tiene = c.proveedorTipo(tipoBuscado);
            if (tiene) {
                System.out.println("El cliente tiene un proveedor de tipo: " + tipoBuscado);
            } else {
                System.out.println("El cliente no tiene proveedores de ese tipo...");
            }
        } else {
            System.out.println("cliente no encontrado...");
        }
    }

    public void listarContratosActivos(String nombreCliente) {
        Cliente c = buscarCliente(nombreCliente);
        if (c != null) {
            System.out.println(c.listarContratos());
        } else {
            System.out.println("cliente no encontrado...");
        }
    }

    public void mostrarProveedoresDisponibles() {
        System.out.println("===proveedores===");
        for(Proveedor p :proveedores) {
            System.out.println("\nNombre: " + p.getNombre() + "\nTipo: " + p.obtenerTipo());
        }
    }
}