/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_consultas;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class BajaPersonaFrame extends JFrame {
    private final PersonaService service;
    private JComboBox<String> comboPersonas;

    public BajaPersonaFrame() {
        this(new PersonaService());
    }

    public BajaPersonaFrame(PersonaService service) {
        this.service = service;
        initComponents();
    }

    private void initComponents() {
        setTitle("Baja de Persona");
        setSize(400, 250);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblTitulo = new JLabel("Selecciona la persona a eliminar:");
        lblTitulo.setBounds(50, 30, 300, 25);
        add(lblTitulo);

        comboPersonas = new JComboBox<>();
        comboPersonas.setBounds(50, 70, 300, 25);
        add(comboPersonas);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(50, 120, 120, 30);
        add(btnEliminar);

        JButton btnVolver = new JButton("Volver");
        btnVolver.setBounds(230, 120, 120, 30);
        add(btnVolver);

        cargarPersonas();

        btnEliminar.addActionListener(this::onEliminar);
        btnVolver.addActionListener(e -> volverMenu());
    }

    private void cargarPersonas() {
        comboPersonas.removeAllItems();
        List<Persona> personas = service.obtenerTodas(); // Método nuevo en PersonaService
        for (Persona p : personas) {
            comboPersonas.addItem(p.getId() + " - " + p.getNombre());
        }
    }

    private void onEliminar(ActionEvent e) {
        String seleccion = (String) comboPersonas.getSelectedItem();
        if (seleccion == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una persona");
            return;
        }
        int personaId = Integer.parseInt(seleccion.split(" - ")[0]);
        boolean ok = service.bajaPersona(personaId); // Método corregido
        if (ok) {
            JOptionPane.showMessageDialog(this, "Persona eliminada correctamente");
            cargarPersonas();
        } else {
            JOptionPane.showMessageDialog(this, "Error al eliminar la persona");
        }
    }

    private void volverMenu() {
        new Sistema_Consultas().setVisible(true);
        dispose();
    }
}