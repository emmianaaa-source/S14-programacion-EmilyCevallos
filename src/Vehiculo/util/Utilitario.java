package Vehiculo.util;

import Vehiculo.negocio.Automovil;
import Vehiculo.negocio.Moto;
import Vehiculo.negocio.Propietario;
import Vehiculo.negocio.Vehiculo;

import java.util.ArrayList;
import java.util.List;

public class Utilitario {
    private List<Propietario>propietarios;
    private List<Vehiculo>vehiculos;

    public Utilitario(){
        propietarios=new ArrayList<>();
        vehiculos=new ArrayList<>();
    }
    public void agregarAutomovil(String marca, String modelo, int anio, Propietario propietario, String tipo, String traccion){
        vehiculos.add(new Automovil(marca,modelo,anio,propietario, tipo, traccion));
    }

    public void agregarMoto(String marca, String modelo, int anio, Propietario propietario, int altura, String encendido){
        vehiculos.add(new Moto(marca, modelo, anio, propietario, altura, encendido));
    }

    public void agregarPropietario(String cedula, String nombre, String telefono){
        propietarios.add(new Propietario(cedula, nombre, telefono));
    }

    public Propietario buscarPropietario(String cedula){
        for (Propietario p : propietarios){
            if (p.getCedula().equals(cedula)){
                return p;
            }
        }
        return null;
    }

    public List<Vehiculo> buscarVehiculoMarca(String marca){
        List<Vehiculo> lista = new ArrayList<>();
        for (Vehiculo v: vehiculos){
            if (v.getMarca().equalsIgnoreCase(marca)){
                lista.add(v);
            }
        }
        return lista;
    }

    public String listarPropietario(){
        String mensaje = "";
        for (Propietario p : propietarios){
            mensaje += p;
            mensaje += "\n";
        }
        return mensaje;
    }

    public String listarVehiculos(){
        StringBuilder sb = new StringBuilder();
        for (Vehiculo v: vehiculos){
            sb.append(v);
            sb.append("\n");
        }
        return sb.toString();
    }

    public void menu(){
        System.out.println("===SISTEMA VEHICULAR===");
        System.out.println("1. ingrear propietario");
        System.out.println("2. ingresar automovil");
        System.out.println("3. ingresar moto");
        System.out.println("4. Mostrar propietarios");
        System.out.println("5. Mostrar vehiculos");
        System.out.println("6. buscar marca");
        System.out.println("7. Mostrar solo Automoviles");
        System.out.println("8. Mostrar solo Motos");
        System.out.println("9. Ver traccion");
        System.out.println("10. Matricular");
        System.out.println("11. salir");
    }

    public String listarAutomovil(){
        StringBuilder sb = new StringBuilder();
        for (Vehiculo v: vehiculos){
            if (v instanceof Automovil){
                sb.append(v);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public String MostrarAutomovilesMarca(String marca){
        StringBuilder sb = new StringBuilder();
        for (Vehiculo v: vehiculos){
            if (v instanceof Automovil){
                if (v.getMarca().equalsIgnoreCase(marca)){
                    Automovil a =  (Automovil) v;
                    sb.append("Anio: " + a.getAnio() + "\nnombre propietario: "
                            + a.getPropietario().getNombre() + "\nTraccion: " + a.getTraccion());
                    sb.append("\n");
                }
            }

        }
        return sb.toString();
    }

    public String listarMotos(){
        StringBuilder sb = new StringBuilder();
        for (Vehiculo v: vehiculos){
            if (v instanceof Moto){
                sb.append(v);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public int matricular(String cedula, String marca, int anio){
        for (Vehiculo v: vehiculos){
            if (v.getMarca().equalsIgnoreCase(marca)){
                if (v.getAnio() == anio){
                    if (v.getPropietario().getCedula().equals(cedula)){
                        return v.matricular();
                    }
                }
            }
        }
        return -1;
    }
}
