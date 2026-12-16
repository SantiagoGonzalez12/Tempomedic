package com.tempomedic;

import com.tempomedic.vista.VentanaInicioSesion;
import javax.swing.SwingUtilities;

public class Launcher {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new VentanaInicioSesion().setVisible(true);
        });
    }
}