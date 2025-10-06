/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_consultas;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

public class ModificarPersonaFrame extends JFrame {
    private final PersonaService service;
    private JComboBox<String> comboPersonas;
    private JTextField txtNombre;
    private JList<String> listTelefonos;
    private JList<String> listDirecciones;

    public ModificarPersonaFrame() {
        this(new PersonaService());
    }

    public ModificarPersonaFrame(PersonaService service) {
        this.service = service;
        initComponents();
    }

    private void initComponents() {
        setTitle("Modificar Persona");
        setSize(500, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblCombo = new JLabel("Seleccione persona:");
        lblCombo.setBounds(20, 20, 150, 25);
        add(lblCombo);

        comboPersonas = new JComboBox<>();
        comboPersonas.setBounds(180, 20, 250, 25);
        add(comboPersonas);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 60, 100, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(120, 60, 310, 25);
        add(txtNombre);

        JLabel lblTelefonos = new JLabel("Teléfonos:");
        lblTelefonos.setBounds(20, 100, 100, 25);
        add(lblTelefonos);

        listTelefonos = new JList<>();
        JScrollPane scrollTel = new JScrollPane(listTelefonos);
        scrollTel.setBounds(120, 100, 310, 60);
        add(scrollTel);

        JLabel lblDirecciones = new JLabel("Direcciones:");
        lblDirecciones.setBounds(20, 170, 100, 25);
        add(lblDirecciones);

        listDirecciones = new JList<>();
        listDirecciones.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane scrollDir = new JScrollPane(listDirecciones);
        scrollDir.setBounds(120, 170, 310, 100);
        add(scrollDir);

        JButton btnCargar = new JButton("Cargar");
        btnCargar.setBounds(50, 290, 100, 30);
        add(btnCargar);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(180, 290, 100, 30);
        add(btnGuardar);

        JButton btnVolver = new JButton("Volver");
        btnVolver.setBounds(310, 290, 100, 30);
        add(btnVolver);

        cargarComboPersonas();

        btnCargar.addActionListener(this::onCargar);
        btnGuardar.addActionListener(this::onGuardar);
        btnVolver.addActionListener(e -> {
            new Sistema_Consultas().setVisible(true);
            dispose();
        });
    }

    private void cargarComboPersonas() {
        comboPersonas.removeAllItems();
        List<Persona> personas = service.obtenerTodas();
        for (Persona p : personas) {
            comboPersonas.addItem(p.getId() + " - " + p.getNombre());
        }
    }

    private void onCargar(ActionEvent e) {
        String seleccion = (String) comboPersonas.getSelectedItem();
        if (seleccion == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una persona");
            return;
        }
        int id = Integer.parseInt(seleccion.split(" - ")[0]);

        // Nombre
        String[] nombreArr = service.obtenerPersonaBasica(id);
        if (nombreArr != null) txtNombre.setText(nombreArr[0]);

        // Teléfonos
        List<String> telefonos = service.obtenerTelefonos(id);
        listTelefonos.setListData(telefonos.toArray(new String[0]));

        // Direcciones
        List<String> direccionesPersona = service.obtenerDirecciones(id);
        List<Object[]> todasDirecciones = service.obtenerTodasDirecciones();
        String[] direccionesTodas = new String[todasDirecciones.size()];
        List<Integer> seleccionIndices = new ArrayList<>();
        for (int i = 0; i < todasDirecciones.size(); i++) {
            Object[] dir = todasDirecciones.get(i);
            direccionesTodas[i] = (String) dir[1];
            if (direccionesPersona.contains(dir[1])) {
                seleccionIndices.add(i);
            }
        }
        listDirecciones.setListData(direccionesTodas);
        int[] indices = seleccionIndices.stream().mapToInt(Integer::intValue).toArray();
        listDirecciones.setSelectedIndices(indices);
    }

    private void onGuardar(ActionEvent e) {
        String seleccion = (String) comboPersonas.getSelectedItem();
        if (seleccion == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una persona");
            return;
        }
        int id = Integer.parseInt(seleccion.split(" - ")[0]);

        String nombre = txtNombre.getText();
        List<String> telefonos = List.of(listTelefonos.getSelectedValuesList().toArray(new String[0]));

        // Convertir direcciones seleccionadas a IDs
        List<Integer> direccionIds = new ArrayList<>();
        List<Object[]> todasDirecciones = service.obtenerTodasDirecciones();
        for (int i : listDirecciones.getSelectedIndices()) {
            direccionIds.add((Integer) todasDirecciones.get(i)[0]);
        }

        boolean ok = service.actualizarPersona(id, nombre, telefonos, direccionIds);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Persona actualizada correctamente");
            cargarComboPersonas();
        } else {
            JOptionPane.showMessageDialog(this, "Error al actualizar la persona");
        }
    }
}