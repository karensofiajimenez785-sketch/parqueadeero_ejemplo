package Asignar_Espacio.vista;

import Asignar_Espacio.modelo.Espacio;
import Asignar_Espacio.servicio.ParqueaderoService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaIngreso extends JFrame {

    private JTextField txtPlaca;
    private JComboBox<String> cbTipo;
    private JComboBox<Espacio> cbEspacios;
    private JButton btnRegistrar;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel lblTotal;

    private ParqueaderoService service;

    public VentanaIngreso(ParqueaderoService service) {
        this.service = service;

        setTitle("Ingreso Vehiculo");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 6, 6));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelFormulario.add(new JLabel("Placa"));
        txtPlaca = new JTextField();
        panelFormulario.add(txtPlaca);

        panelFormulario.add(new JLabel("Tipo"));
        cbTipo = new JComboBox<>();
        cbTipo.addItem("Carro");
        cbTipo.addItem("Moto");
        panelFormulario.add(cbTipo);

        panelFormulario.add(new JLabel("Espacio"));
        cbEspacios = new JComboBox<>();
        panelFormulario.add(cbEspacios);

        btnRegistrar = new JButton("Registrar");
        panelFormulario.add(btnRegistrar);

        add(panelFormulario, BorderLayout.NORTH);

        String columnas[] = {"Placa", "Tipo", "Espacio"};
        modelo = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JButton btnSalida = new JButton("Liberar espacio");
        lblTotal = new JLabel("Espacios disponibles: 0");
        panelInferior.add(btnSalida);
        panelInferior.add(lblTotal);
        add(panelInferior, BorderLayout.SOUTH);

        btnRegistrar.addActionListener(e -> registrarVehiculo());
        btnSalida.addActionListener(e -> liberarEspacio());

        cargarEspacios();
        actualizarTotal();

        setVisible(true);
    }

    private void cargarEspacios() {
        cbEspacios.removeAllItems();
        for (Espacio e : service.obtenerEspaciosDisponibles()) {
            cbEspacios.addItem(e);
        }
    }

    private void actualizarTotal() {
        int disponibles = service.obtenerEspaciosDisponibles().size();
        lblTotal.setText("Espacios disponibles: " + disponibles);
    }

    private void registrarVehiculo() {
        String placa = txtPlaca.getText().trim();
        if (placa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese la placa.");
            return;
        }

        String tipo = cbTipo.getSelectedItem().toString();
        Espacio espacio = (Espacio) cbEspacios.getSelectedItem();

        if (espacio == null) {
            JOptionPane.showMessageDialog(this, "No hay espacios disponibles.");
            return;
        }

        service.registrarVehiculo(placa, tipo, espacio);
        modelo.addRow(new Object[]{placa, tipo, espacio.getNumero()});
        cargarEspacios();
        actualizarTotal();

        txtPlaca.setText("");
        cbTipo.setSelectedIndex(0);

        JOptionPane.showMessageDialog(this, "Vehículo registrado.");
    }

    private void liberarEspacio() {
        Espacio espacio = (Espacio) cbEspacios.getSelectedItem();
        if (espacio == null) {
            JOptionPane.showMessageDialog(this, "No hay espacio seleccionado.");
            return;
        }

        espacio.setEstado("DISPONIBLE");
        cargarEspacios();
        actualizarTotal();
        JOptionPane.showMessageDialog(this, "Espacio liberado.");
    }

    private void registrarVehiculo(){

        String placa = txtPlaca.getText();

        String tipo = cbTipo.getSelectedItem().toString();

        Espacio espacio = (Espacio) cbEspacios.getSelectedItem();

        service.registrarVehiculo(placa,tipo,espacio);

        JOptionPane.showMessageDialog(null,"Vehiculo registrado");

        cargarEspacios();

    }



}