package Asignar_Espacio.modelo;
import Asignar_Espacio.servicio.ParqueaderoService;
import Asignar_Espacio.vista.BuscarVehiculo;
import Asignar_Espacio.vista.VentanaIngreso;
import Asignar_Espacio.modelo.Espacio;
import Asignar_Espacio.modelo.Vehiculo;
public class Espacio {

    private int id;
    private String numero;
    private String estado;

    public Espacio(int id, String numero) {

        this.id = id;
        this.numero = numero;
        this.estado = "DISPONIBLE";

    }

    public int getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {

        return numero;

    }

}
