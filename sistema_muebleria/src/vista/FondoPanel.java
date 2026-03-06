/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.JPanel;
import javax.swing.ImageIcon;

public class FondoPanel extends JPanel {
    private Image imagen;

    public FondoPanel(String rutaImagen) {
        // Carga la imagen (ruta relativa al classpath o absoluta)
        this.imagen = new ImageIcon(getClass().getResource(rutaImagen)).getImage();
        // Opcional: ajusta tamaño preferido
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Dibuja la imagen para rellenar todo el panel
        g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
    }
}
