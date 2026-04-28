package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana extends JFrame {
    private JTabbedPane gestorPestanas;
    
    public Ventana() {
        super("Ventana Creativa con Grid");
        setSize(450, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Gestor de pestañas
        gestorPestanas = new JTabbedPane();
        
        JPanel panelFormulario = new JPanel();
        // GridLayou
        panelFormulario.setLayout(new GridLayout(3, 2, 15, 15));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Componentes
        JLabel etiqueta = new JLabel("Ingresa tu nombre:");
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 14));
        
        JTextField texto = new JTextField();
        
        JLabel etiquetaCiudad = new JLabel("Ciudad (Opcional):");
        etiquetaCiudad.setFont(new Font("SansSerif", Font.BOLD, 14));
        
        JTextField textoCiudad = new JTextField();
        
        JButton boton = new JButton("Saludar");
        boton.setBackground(new Color(70, 130, 180));
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        
        panelFormulario.add(etiqueta);
        panelFormulario.add(texto);
        panelFormulario.add(etiquetaCiudad);
        panelFormulario.add(textoCiudad);
        panelFormulario.add(new JLabel(""));
        panelFormulario.add(boton);
        
        gestorPestanas.addTab("Formulario", panelFormulario);
        
        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = texto.getText().trim();
                
                if (!nombre.isEmpty()) {
                    abrirPestanaSaludo(nombre);
                    texto.setText(""); // Limpiar el campo
                } else {
                    JOptionPane.showMessageDialog(Ventana.this, "¡Debes escribir un nombre primero!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        getContentPane().add(gestorPestanas);
    }
    
    private void abrirPestanaSaludo(String nombre) {
        JPanel panelSaludo = new JPanel();
        panelSaludo.setLayout(new BorderLayout());
        panelSaludo.setBackground(new Color(240, 248, 255));
        
        JLabel mensaje = new JLabel("¡Hola " + nombre + ", bienvenido!", SwingConstants.CENTER);
        mensaje.setFont(new Font("Serif", Font.ITALIC | Font.BOLD, 22));
        mensaje.setForeground(new Color(34, 139, 34));
        
        panelSaludo.add(mensaje, BorderLayout.CENTER);
     
        gestorPestanas.addTab("Saludo para " + nombre, panelSaludo);
        int ultimaPestana = gestorPestanas.getTabCount() - 1;
        gestorPestanas.setSelectedIndex(ultimaPestana);
    }
}