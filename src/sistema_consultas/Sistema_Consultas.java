/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistema_consultas;


import javax.swing.*;

public class Sistema_Consultas extends JFrame {
    private final PersonaService service = new PersonaService();

    public Sistema_Consultas() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Sistema de Consultas");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton btnAlta = new JButton("Alta Persona");
        btnAlta.setBounds(120, 40, 150, 30);
        add(btnAlta);

        JButton btnBaja = new JButton("Baja Persona");
        btnBaja.setBounds(120, 90, 150, 30);
        add(btnBaja);

        JButton btnModificar = new JButton("Modificar Persona");
        btnModificar.setBounds(120, 140, 150, 30);
        add(btnModificar);

        JButton btnConsulta = new JButton("Consultar Personas");
        btnConsulta.setBounds(120, 190, 150, 30);
        add(btnConsulta);

        btnAlta.addActionListener(e -> abrir(new AltaPersonaFrame(service)));
        btnBaja.addActionListener(e -> abrir(new BajaPersonaFrame(service)));
        btnModificar.addActionListener(e -> abrir(new ModificarPersonaFrame(service)));
        btnConsulta.addActionListener(e -> abrir(new ConsultaPersonaFrame(service)));
    }

    private void abrir(JFrame frame) {
        frame.setVisible(true);
        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Sistema_Consultas().setVisible(true));
    }
}