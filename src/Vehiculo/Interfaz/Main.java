package Vehiculo.Interfaz;

import Vehiculo.negocio.Automovil;
import Vehiculo.negocio.Propietario;
import Vehiculo.negocio.Vehiculo;
import Vehiculo.util.Utilitario;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Utilitario u = new Utilitario();

        int opcion;
        String cedula, nombre, telefono;
        String marca, modelo;
        int anio;

        String tipoAuto, traccion;
        int altura; String encendido;

        do{
            u.menu();
            opcion = Integer.parseInt(sc.nextLine());

            switch(opcion){
                case 1:
                    System.out.println("Ingrese cedula:");
                    cedula = sc.nextLine();
                    Propietario p = u.buscarPropietario(cedula);
                    if (p == null){
                        System.out.println("Ingrese nombre:");
                        nombre = sc.nextLine();
                        System.out.println("Ingrese telefono:");
                        telefono = sc.nextLine();
                        u.agregarPropietario(cedula, nombre, telefono);
                        System.out.println("Propietario registrado.");
                    }
                    break;

                case 2: // REGISTRAR AUTOMOVIL
                    System.out.println("Ingrese la cedula del propietario:");
                    cedula = sc.nextLine();
                    // PASO CRÍTICO: Buscar si el dueño existe
                    Propietario propAuto = u.buscarPropietario(cedula);

                    if(propAuto != null) {
                        System.out.println("Propietario encontrado: " + propAuto.getNombre());
                        System.out.println("Ingrese marca:");
                        marca = sc.nextLine();
                        System.out.println("Ingrese PRACTICA.hospital.modelo:");
                        modelo = sc.nextLine();
                        System.out.println("Ingrese año:");
                        anio = Integer.parseInt(sc.nextLine());
                        System.out.println("Tipo de auto (Sedan/SUV):");
                        tipoAuto = sc.nextLine();
                        System.out.println("Tracción (4x2/4x4):");
                        traccion = sc.nextLine();

                        // Llamamos al metodo corregido con todos los parametros
                        u.agregarAutomovil(marca, modelo, anio, propAuto, tipoAuto, traccion);
                    } else {
                        System.out.println("Error: Propietario no existe. Registrelo primero.");
                    }
                    break;

                case 3: // REGISTRAR MOTO
                    System.out.println("Ingrese la cedula del propietario:");
                    cedula = sc.nextLine();
                    Propietario propMoto = u.buscarPropietario(cedula);

                    if(propMoto != null) {
                        System.out.println("Ingrese marca:");
                        marca = sc.nextLine();
                        System.out.println("Ingrese PRACTICA.hospital.modelo:");
                        modelo = sc.nextLine();
                        System.out.println("Ingrese año:");
                        anio = Integer.parseInt(sc.nextLine());
                        System.out.println("Altura (cm):");
                        altura = Integer.parseInt(sc.nextLine());
                        System.out.println("Encendido (Electrico/Patada):");
                        encendido = sc.nextLine();

                        u.agregarMoto(marca, modelo, anio, propMoto, altura, encendido);
                    } else {
                        System.out.println("Error: Propietario no encontrado.");
                    }
                    break;

                case 4: // LISTAR PROPIETARIOS
                    System.out.println(u.listarPropietario());
                    break;

                case 5:
                    System.out.println(u.listarVehiculos());
                    break;

                case 6: // BUSCAR POR MARCA
                    System.out.println("Ingrese marca a buscar:");
                    marca = sc.nextLine();
                    List<Vehiculo> encontrados = u.buscarVehiculoMarca(marca);
                    for(Vehiculo v : encontrados){
                        System.out.println(v); // Polimorfismo en acción
                    }
                    break;

                case 7: //mostrar automovil
                    System.out.println("Mostrar automoviles");
                    System.out.println(u.listarAutomovil());
                    break;

                case 8:
                    System.out.println("Mostrar motos");
                    System.out.println(u.listarMotos());
                    break;

                case 9:
                    System.out.println("ingrese la marca para consultar traccion: ");
                    marca = sc.nextLine();
                    String reporte = u.MostrarAutomovilesMarca(marca);
                    if (reporte.isEmpty()){
                        System.out.println("no hay uantos registrados");
                    }else{
                        System.out.println(reporte);
                    }
                    break;
                case 10:
                    System.out.println("Matricular:");
                    System.out.println("Escriba cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Escriba marca del vehiculo: ");
                    marca = sc.nextLine();
                    System.out.println("Escriba el anio: ");
                    anio = Integer.parseInt(sc.nextLine());
                    int valor = u.matricular(cedula, marca, anio);
                    if (valor != -1){
                        System.out.println("el valor a pagar es: " + valor);
                    }else{
                        System.out.println("no fue posible realizar la matricula...");
                    }
                    break;

                case 11:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion no valida");
                    break;
            }

        } while(opcion != 11);
    }
}