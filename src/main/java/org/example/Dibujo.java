package org.example;

import javax.swing.*;
import java.awt.*;

public class Dibujo extends JFrame {
    
    public Dibujo() {
        super("Ventana Gráfica: La Casita");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        Container cp = getContentPane();
        cp.add(new PanelCasita());
    }
    
    class PanelCasita extends JPanel {
        public PanelCasita() {
            setBackground(new Color(135, 206, 235)); // Fondo
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            
            // Activar antialiasing
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Césped
            g2d.setColor(new Color(34, 139, 34));
            g2d.fillRect(0, 300, 400, 150);
            
            // Rectángulo
            g2d.setColor(new Color(255, 228, 196));
            g2d.fillRect(100, 150, 200, 150);
            
            // Borde negro
            g2d.setColor(Color.BLACK);
            g2d.setStroke(new BasicStroke(2));
            g2d.drawRect(100, 150, 200, 150);
            
            // Techo
            g2d.setColor(new Color(178, 34, 34));
            int[] xPoints = {80, 200, 320};
            int[] yPoints = {150, 60, 150};
            g2d.fillPolygon(xPoints, yPoints, 3);
            
            // Borde negro
            g2d.setColor(Color.BLACK);
            g2d.drawPolygon(xPoints, yPoints, 3);
            
            // Puerta
            g2d.setColor(new Color(139, 69, 19));
            g2d.fillRect(170, 220, 60, 80);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(170, 220, 60, 80);
            
            // Pomo de la puerta
            g2d.setColor(Color.YELLOW);
            g2d.fillOval(215, 260, 10, 10);
            g2d.setColor(Color.BLACK);
            g2d.drawOval(215, 260, 10, 10);
            
            // Ventana Izquierda
            g2d.setColor(new Color(173, 216, 230));
            g2d.fillRect(120, 180, 40, 40);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(120, 180, 40, 40);
            g2d.drawLine(140, 180, 140, 220);
            g2d.drawLine(120, 200, 160, 200);
            
            // Ventana Derecha
            g2d.setColor(new Color(173, 216, 230));
            g2d.fillRect(240, 180, 40, 40);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(240, 180, 40, 40);
            g2d.drawLine(260, 180, 260, 220);
            g2d.drawLine(240, 200, 280, 200);
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Dibujo().setVisible(true));
    }
}