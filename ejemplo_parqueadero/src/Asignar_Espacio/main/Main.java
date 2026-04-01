package Asignar_Espacio.main;

import Asignar_Espacio.servicio.ParqueaderoService;
import Asignar_Espacio.vista.BuscarVehiculo;
import Asignar_Espacio.vista.VentanaIngreso;
import Asignar_Espacio.modelo.Espacio;
import Asignar_Espacio.modelo.Vehiculo;

public class Main {

    public static void main(String[] args) {

        ParqueaderoService service = new ParqueaderoService();

        new VentanaIngreso(service);

        new BuscarVehiculo(service);

    }

}
