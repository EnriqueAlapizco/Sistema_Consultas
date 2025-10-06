/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_consultas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ConsultaPersonaFrame extends JFrame {
    private final PersonaService service;
    private JTable tabla;

    public ConsultaPersonaFrame() {
        this(new PersonaService());
    }

    public ConsultaPersonaFrame(PersonaService service) {
        this.service = service;
        initComponents();
    }

    private void initComponents() {
        setTitle("Consulta de Personas");
        setSize(600, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        tabla = new JTable();
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 20, 550, 280);
        add(scroll);

        JButton btnVolver = new JButton("Volver");
        btnVolver.setBounds(240, 320, 100, 30);
        add(btnVolver);

        cargarPersonas();

        btnVolver.addActionListener(e -> volverMenu());
    }

    private void cargarPersonas() {
        List<Persona> personas = service.obtenerTodas(); // Método nuevo en PersonaService

        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Teléfonos", "Direcciones"}, 0);

        for (Persona p : personas) {
            model.addRow(new Object[]{
                    p.getId(),
                    p.getNombre(),
                    String.join(", ", p.getTelefonos()),
                    obtenerNombresDirecciones(p)
            });
        }

        tabla.setModel(model);
    }

    private String obtenerNombresDirecciones(Persona p) {
        List<String> direcciones = service.obtenerDirecciones(p.getId());
        return String.join("; ", direcciones);
    }

    private void volverMenu() {
        new Sistema_Consultas().setVisible(true);
        dispose();
    }
}