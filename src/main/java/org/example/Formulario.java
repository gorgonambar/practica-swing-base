package org.example;

import javax.swing.*;
import java.awt.*;

public class Formulario extends JFrame {
    
    private JTextField txtNombre;
    private JSpinner spnEdad;
    private JRadioButton rbMacho, rbHembra;
    private JComboBox<String> cmbPelaje;
    private JCheckBox chkVacunado;
    private JButton btnGuardar;
    
    public Formulario() {
        super("Registro Felino");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 280);
        setLocationRelativeTo(null);
        
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());
        
        // Panel principal
        JPanel panelCentral = new JPanel(new GridLayout(5, 2, 10, 15));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Campo de texto
        panelCentral.add(new JLabel("Nombre del gato:"));
        txtNombre = new JTextField();
        panelCentral.add(txtNombre);
        
        // Selector numérico
        panelCentral.add(new JLabel("Edad (meses):"));
        // Valores iniciales
        spnEdad = new JSpinner(new SpinnerNumberModel(1, 1, 240, 1));
        panelCentral.add(spnEdad);
        
        // Radio Buttons
        panelCentral.add(new JLabel("Sexo:"));
        JPanel panelSexo = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        rbMacho = new JRadioButton("Macho");
        rbHembra = new JRadioButton("Hembra");
        
        // ButtonGroup
        ButtonGroup bgSexo = new ButtonGroup();
        bgSexo.add(rbMacho);
        bgSexo.add(rbHembra);
        rbMacho.setSelected(true); // Seleccionado por defecto
        
        panelSexo.add(rbMacho);
        panelSexo.add(rbHembra);
        panelCentral.add(panelSexo);
        
        // Menú desplegable
        panelCentral.add(new JLabel("Pelaje:"));
        String[] opcionesPelaje = {"Atigrado", "Negro", "Blanco", "Carey", "Naranja"};
        cmbPelaje = new JComboBox<>(opcionesPelaje);
        panelCentral.add(cmbPelaje);
        
        // Casilla de verificación de Sí/No
        panelCentral.add(new JLabel("Salud:"));
        chkVacunado = new JCheckBox("Vacunación al día");
        panelCentral.add(chkVacunado);
        
        // Botón Guardar
        btnGuardar = new JButton("Guardar Registro");
        btnGuardar.setBackground(new Color(70, 130, 180));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        
        // Añadir paneles
        cp.add(panelCentral, BorderLayout.CENTER);
        cp.add(btnGuardar, BorderLayout.SOUTH);
        
        // Recolectar y mostrar la información
        btnGuardar.addActionListener(e -> recopilarDatos());
    }
    
    private void recopilarDatos() {
        // Obtenemos los valores
        String nombre = txtNombre.getText().trim();
        int edad = (int) spnEdad.getValue();
        String sexo = rbMacho.isSelected() ? "Macho" : "Hembra";
        String pelaje = (String) cmbPelaje.getSelectedItem();
        String vacunas = chkVacunado.isSelected() ? "Sí" : "No";
        
        // Validación
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, ingresa el nombre.", "Dato Faltante", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Mensaje final
        String resumen = String.format("Gato registrado con éxito:\n\n" +
                                               "Nombre: %s\nEdad: %d meses\nSexo: %s\nPelaje: %s\nVacunado: %s",
                nombre, edad, sexo, pelaje, vacunas);
        
        JOptionPane.showMessageDialog(this, resumen, "Registro Completo", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Formulario().setVisible(true));
    }
}