package Asignar_Espacio.servicio;
import Asignar_Espacio.modelo.Espacio;
import Asignar_Espacio.modelo.Vehiculo;
import Asignar_Espacio.servicio.ParqueaderoService;
import Asignar_Espacio.vista.BuscarVehiculo;
import Asignar_Espacio.vista.VentanaIngreso;

import java.util.ArrayList;

public class ParqueaderoService {

    private ArrayList<Espacio> espacios = new ArrayList<>();
    private ArrayList<Vehiculo> vehiculos = new ArrayList<>();

    public ParqueaderoService(){

        espacios.add(new Espacio(1,"A1"));
        espacios.add(new Espacio(2,"A2"));
        espacios.add(new Espacio(3,"B1"));
        espacios.add(new Espacio(4,"B2"));

    }

    public ArrayList<Espacio> obtenerEspaciosDisponibles(){

        ArrayList<Espacio> disponibles = new ArrayList<>();

        for(Espacio e : espacios){

            if(e.getEstado().equals("DISPONIBLE")){

                disponibles.add(e);

            }

        }

        return disponibles;

    }

    public void registrarVehiculo(String placa,String tipo,Espacio espacio){

        boolean activo = false;
        Vehiculo v = new Vehiculo(placa,tipo,espacio, activo);

        vehiculos.add(v);

        espacio.setEstado("OCUPADO");

    }

    public ArrayList<Vehiculo> getVehiculos(){

        return vehiculos;

    }
    public Vehiculo buscarVehiculo(String placa){

        for(Vehiculo v : vehiculos){

            if(v.getPlaca().equalsIgnoreCase(placa)){

                return v;

            }

        }

        return null;

    }
}