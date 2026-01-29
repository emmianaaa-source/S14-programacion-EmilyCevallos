package Proveedor.Interfaz;

import Proveedor.Util.Util;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Util u = new Util();

        int opcion = 0;
        String nombre;
        String pais;
        String nombreCli;
        String nombreProv;
        String tipo;
        int tipoInt;
        int duracion;
        double precio;

        do {
            menu();
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    System.out.println("\n--- Agregar Proveedor ---");
                    System.out.print("Nombre del proveedor: ");
                    nombre = sc.nextLine();
                    System.out.print("pais: ");
                    pais = sc.nextLine();
                    System.out.println("Seleccione el tipo:");
                    System.out.println("1. Proveedor cloud");
                    System.out.println("2. Proveedor saas");
                    System.out.println("3. Pasarela de pagos");
                    System.out.print("opcion: ");
                    tipoInt = Integer.parseInt(sc.nextLine());
                    u.registrarProveedor(nombre, pais, tipoInt);
                    break;

                case 2:
                    System.out.println("\n--- Agregar liente ---");
                    System.out.print("Nombre del cliente: ");
                    nombre = sc.nextLine();
                    u.registrarCliente(nombre);
                    break;

                case 3:
                    System.out.println("\n--- Crear contrato en proveedor ---");
                    u.mostrarProveedoresDisponibles();
                    System.out.print("Escriba el nombre del proveedor: ");
                    nombreProv = sc.nextLine();
                    System.out.print("Precio mensual del contrato: ");
                    precio = Double.parseDouble(sc.nextLine());
                    System.out.print("Duracion en meses: ");
                    duracion = Integer.parseInt(sc.nextLine());
                    u.agregarContratoProveedor(nombreProv, precio, duracion);
                    break;

                case 4:
                    System.out.println("\n--- Contratar Servicio ---");
                    System.out.print("Nombre del cliente: ");
                    nombreCli = sc.nextLine();
                    System.out.print("Nombre del Proveedor: ");
                    nombreProv = sc.nextLine();
                    u.clienteContrataProveedor(nombreCli, nombreProv);
                    break;

                case 5: // VERIFICAR TIPO
                    System.out.println("\n--- Tipo de Servicio ---");
                    System.out.print("Nombre del cliente: ");
                    nombreCli = sc.nextLine();
                    System.out.print("Tipo a buscar: ");
                    tipo = sc.nextLine();

                    u.verificarTipoCliente(nombreCli, tipo);
                    break;

                case 6: // LISTAR CONTRATOS
                    System.out.println("\n--- Reporte de contratos ---");
                    System.out.print("Nombre del cliente: ");
                    nombreCli = sc.nextLine();

                    u.listarContratosActivos(nombreCli);
                    break;

                case 7:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion no valida...");
            }
        } while (opcion != 7);
    }

    public static void menu() {
        System.out.println("\n===Sistema Proveedores===");
        System.out.println("1. Registrar proveedor");
        System.out.println("2. Registrar cliente empresa");
        System.out.println("3. Crear contrato");
        System.out.println("4. Cliente contrata a proveedor");
        System.out.println("5. Verificar si cliente tiene un tipo específico");
        System.out.println("6. listar contratos activos");
        System.out.println("7. Salir");
        System.out.print("Elija una opcion: ");
    }
}