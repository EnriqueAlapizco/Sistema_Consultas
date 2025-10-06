/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_consultas;


import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

public class AltaPersonaFrame extends JFrame {
    private final PersonaService service;

    private JTextField txtNombre;
    private JTextArea txtTelefonos;
    private JTextArea txtDirecciones;

    // Constructor por defecto
    public AltaPersonaFrame() {
        this(new PersonaService());
    }

    // Constructor con inyección de dependencia
    public AltaPersonaFrame(PersonaService service) {
        this.service = service;
        initComponents();
    }

    private void initComponents() {
        setTitle("Alta de Persona");
        setSize(400, 350);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 30, 100, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(130, 30, 200, 25);
        add(txtNombre);

        JLabel lblTelefonos = new JLabel("Teléfonos (uno por línea):");
        lblTelefonos.setBounds(30, 70, 200, 25);
        add(lblTelefonos);

        txtTelefonos = new JTextArea();
        JScrollPane scrollT = new JScrollPane(txtTelefonos);
        scrollT.setBounds(30, 100, 300, 60);
        add(scrollT);

        JLabel lblDirecciones = new JLabel("Direcciones (una por línea):");
        lblDirecciones.setBounds(30, 170, 200, 25);
        add(lblDirecciones);

        txtDirecciones = new JTextArea();
        JScrollPane scrollD = new JScrollPane(txtDirecciones);
        scrollD.setBounds(30, 200, 300, 60);
        add(scrollD);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(50, 270, 100, 30);
        add(btnGuardar);

        JButton btnVolver = new JButton("Volver");
        btnVolver.setBounds(220, 270, 100, 30);
        add(btnVolver);

        btnGuardar.addActionListener(this::onGuardar);
        btnVolver.addActionListener(e -> volverMenu());
    }

    private void onGuardar(ActionEvent e) {
        String nombre = txtNombre.getText().trim();
        List<String> telefonos = List.of(txtTelefonos.getText().split("\n"));
        List<String> direcciones = List.of(txtDirecciones.getText().split("\n"));

        boolean ok = service.altaPersona(nombre, telefonos, direcciones);

        if (ok) {
            JOptionPane.showMessageDialog(this, "Persona registrada correctamente");
            txtNombre.setText("");
            txtTelefonos.setText("");
            txtDirecciones.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar persona");
        }
    }

    private void volverMenu() {
        new Sistema_Consultas().setVisible(true);
        dispose();
    }
}