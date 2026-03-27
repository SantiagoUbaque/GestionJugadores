package Ulibre.GestionJugadores.gui;

import Ulibre.GestionJugadores.modelo.*;
import Ulibre.GestionJugadores.servicio.ServicioJugador;

import javax.swing.*;
import java.awt.*;

public class Ventana extends JFrame {

    private JTextField txtNombre, txtId, txtEdad, txtNumero, txtEquipoNombre;
    private JComboBox<Posicion> comboPosicion;
    private JTextArea areaResultado;

    private ServicioJugador servicio;

    public Ventana(ServicioJugador servicio) {

        this.servicio = servicio;

        setTitle("Registro de Jugador");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6,2,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        txtNombre = new JTextField();
        txtId = new JTextField();
        txtEdad = new JTextField();
        txtNumero = new JTextField();
        txtEquipoNombre = new JTextField();

        comboPosicion = new JComboBox<>(Posicion.values());

        areaResultado = new JTextArea(5,20);
        areaResultado.setEditable(false);

        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);

        panel.add(new JLabel("Identificación:"));
        panel.add(txtId);

        panel.add(new JLabel("Edad:"));
        panel.add(txtEdad);

        panel.add(new JLabel("Posición:"));
        panel.add(comboPosicion);

        panel.add(new JLabel("Número:"));
        panel.add(txtNumero);

        panel.add(new JLabel("Equipo:"));
        panel.add(txtEquipoNombre);

        JButton btnGuardar = new JButton("Guardar");

        btnGuardar.addActionListener(e -> guardarJugador());

        add(panel, BorderLayout.NORTH);
        add(btnGuardar, BorderLayout.CENTER);
        add(new JScrollPane(areaResultado), BorderLayout.SOUTH);

        setVisible(true);
    }

    private void guardarJugador() {
        try {
            Jugador jugador = new Jugador();
            Equipo equipo = new Equipo();

            jugador.setNombre(txtNombre.getText());
            jugador.setIdentificacion(txtId.getText());
            jugador.setEdad(Integer.parseInt(txtEdad.getText()));
            jugador.setNumero(Integer.parseInt(txtNumero.getText()));
            jugador.setPosicion((Posicion) comboPosicion.getSelectedItem());

            equipo.setNombre(txtEquipoNombre.getText());
            jugador.setEquipo(equipo);

            Jugador guardado = servicio.guardar(jugador);

            areaResultado.setText(guardado.toString());

            JOptionPane.showMessageDialog(this,
                    "Jugador " + guardado.getNombre() +
                            " del equipo " + guardado.getEquipo().getNombre() +
                            " se guardó correctamente");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar jugador");
            ex.printStackTrace();
        }
    }
}