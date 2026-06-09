package com.catastro;

import com.catastro.controller.PredioController;
import com.catastro.view.VentanaPrincipal;

import javax.swing.*;


public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) { }

        SwingUtilities.invokeLater(() -> {
            PredioController controller = new PredioController();
            VentanaPrincipal vista = new VentanaPrincipal(controller);
            controller.setVista(vista);
            vista.setVisible(true);
        });
    }
}
