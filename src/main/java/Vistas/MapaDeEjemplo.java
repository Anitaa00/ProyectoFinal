/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vistas;

import Logica.GrafoTurismo;
import Logica.Nodo;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

/**
 *
 * @author agano
 */
public class MapaDeEjemplo extends JPanel{
    
     private BufferedImage imagenMapa;
    private double escala = 1.0;

    public MapaDeEjemplo() {
        // Configurar el tamaño preferido del panel
        setPreferredSize(new Dimension(800, 600));
        // imagen de prueba
        cargarImagen();
    }
    
  private void cargarImagen() {
    try {
        
        String[] rutasPosibles = {
            "/Recursos/dembo.jpg",                            // Desde resources
            "src/main/resources/Recursos/dembo.jpg",          // Ruta relativa resources
            "src/main/java/Recursos/dembo.jpg",               // Ruta relativa java
            "C:/Users/agano/OneDrive/Documentos/NetBeansProjects/ProyectoFinal/src/main/java/Recursos/dembo.jpg" // Absoluta
        };
        
        for (String ruta : rutasPosibles) {
            try {
                if (ruta.startsWith("/")) {
                    // Desde classpath
                    imagenMapa = ImageIO.read(getClass().getResource(ruta));
                } else {
                    // Desde sistema de archivos
                    imagenMapa = ImageIO.read(new File(ruta));
                }
                
                if (imagenMapa != null) {
                    System.out.println("Imagen cargada desde: " + ruta);
                    break;
                }
            } catch (Exception e) {
                // Continuar con la siguiente ruta
                System.out.println("No se pudo cargar desde: " + ruta);
            }
        }
        
        
        if (imagenMapa == null) {
            System.err.println("No se pudo cargar la imagen desde ninguna ruta");
            crearImagenPorDefecto();
        }
        
    } catch (Exception ex) {
        System.err.println("Error crítico al cargar la imagen: " + ex.getMessage());
        crearImagenPorDefecto();
    }
}
    
    private void crearImagenPorDefecto() {
       
        imagenMapa = new BufferedImage(800, 600, BufferedImage.TYPE_INT_RGB);
        Graphics g = imagenMapa.getGraphics();
        g.setColor(java.awt.Color.LIGHT_GRAY);
        g.fillRect(0, 0, 800, 600);
        g.setColor(java.awt.Color.BLACK);
        g.drawString("Mapa no disponible - Imagen: dembo.jpg", 300, 300);
        g.dispose();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        
        if (imagenMapa != null) {
            // Dibujar la imagen escalada para que ocupe todo el panel
            g.drawImage(imagenMapa, 0, 0, getWidth(), getHeight(), this);
            
            
            g.setColor(java.awt.Color.RED);
            g.drawString("Mapa de Prueba - Dembo", 10, 20);
            g.drawString("Escala: " + escala, 10, 40);
        }
    }
    
   
    public void setEscala(double escala) {
        this.escala = escala;
        repaint(); 
    }
    
    public double getEscala() {
        return escala;
    }

    
}
