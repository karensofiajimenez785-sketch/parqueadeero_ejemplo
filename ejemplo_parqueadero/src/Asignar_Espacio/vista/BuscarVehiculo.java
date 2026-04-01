package Asignar_Espacio.vista;

import Asignar_Espacio.modelo.Vehiculo;
import Asignar_Espacio.servicio.ParqueaderoService;
import Asignar_Espacio.vista.BuscarVehiculo;
import Asignar_Espacio.vista.VentanaIngreso;
import Asignar_Espacio.modelo.Espacio;

import javax.swing.*;
import java.awt.*;
public class BuscarVehiculo extends JFrame {

    private JTextField txtPlaca;

    private JButton btnBuscar;

    private JTextArea areaResultado;

    private ParqueaderoService service;

    public BuscarVehiculo(ParqueaderoService service){

        this.service = service;

        setTitle("Buscar Vehiculo");

        setSize(400,300);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel panelSuperior = new JPanel(new GridLayout(2,2));

        panelSuperior.add(new JLabel("Placa"));

        txtPlaca = new JTextField();

        panelSuperior.add(txtPlaca);

        btnBuscar = new JButton("Buscar");

        panelSuperior.add(btnBuscar);

        add(panelSuperior,BorderLayout.NORTH);

        areaResultado = new JTextArea();

        add(areaResultado,BorderLayout.CENTER);

        btnBuscar.addActionListener(e -> buscar());

    }

    private void buscar(){

        String placa = txtPlaca.getText();

        Vehiculo v = service.buscarVehiculo(placa);

        if(v!=null){

            String estado;

            if(v.isActivo()){

                estado="ACTIVO";

            }
            else{

                estado="RETIRADO";

            }

            areaResultado.setText(

                    "Placa: "+v.getPlaca()+
                            "\nTipo: "+v.getTipo()+
                            "\nEspacio: "+v.getEspacio().getNumero()+
                            "\nEstado: "+estado

            );

        }
        else{

            areaResultado.setText("Vehiculo no encontrado");

        }

    }

}