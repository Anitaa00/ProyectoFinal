/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyectofinal;

import Vistas.VentanaMenu;

/**
 *
 * @author agano
 */
public class ProyectoFinal {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        
            /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VentanaMenu().setVisible(true);
            }
        });
        
        
    }
}
