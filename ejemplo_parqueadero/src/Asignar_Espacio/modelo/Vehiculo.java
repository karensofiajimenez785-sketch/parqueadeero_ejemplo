package Asignar_Espacio.modelo;

import Asignar_Espacio.servicio.ParqueaderoService;
import Asignar_Espacio.vista.BuscarVehiculo;
import Asignar_Espacio.vista.VentanaIngreso;
import Asignar_Espacio.modelo.Espacio;
import Asignar_Espacio.modelo.Vehiculo;

public class Vehiculo {

    private String placa;
    private String tipo;
    private Espacio espacio;
    private boolean activo;

    public Vehiculo(String placa, String tipo, Espacio espacio, boolean activo ) {

        this.placa = placa;
        this.tipo = tipo;
        this.espacio = espacio;
        this.activo = true;

    }

    public String getPlaca() {
        return placa;
    }

    public String getTipo() {
        return tipo;
    }

    public Espacio getEspacio() {
        return espacio;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
