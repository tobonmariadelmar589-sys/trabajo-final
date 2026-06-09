package com.catastro.controller;

import com.catastro.model.ListaPredios;
import com.catastro.model.ListaPredios.ResultadoBusqueda;
import com.catastro.util.CsvReader;
import com.catastro.view.VentanaPrincipal;

import javax.swing.*;
import java.io.File;


public class PredioController {

    private final ListaPredios modelo;
    private VentanaPrincipal vista;

    private int columnaOrdenada = -1;

    public PredioController() {
        this.modelo = new ListaPredios();
    }

    public void setVista(VentanaPrincipal vista) {
        this.vista = vista;
    }


    public void cargarArchivo() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccionar archivo predios.csv");
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                "Archivos CSV (*.csv)", "csv"));

        int resultado = chooser.showOpenDialog(vista);
        if (resultado != JFileChooser.APPROVE_OPTION) return;

        File archivo = chooser.getSelectedFile();
        vista.mostrarEstado("Cargando archivo, espere...");

        SwingWorker<Long, Void> worker = new SwingWorker<>() {
            @Override
            protected Long doInBackground() throws Exception {
                return CsvReader.cargar(archivo.getAbsolutePath(), modelo);
            }

            @Override
            protected void done() {
                try {
                    long ms = get();
                    columnaOrdenada = -1;
                    vista.actualizarTabla(modelo.getPredios());
                    vista.mostrarEstado(String.format(
                            "✔ %,d registros cargados en %d ms  |  Archivo: %s",
                            modelo.getTamano(), ms, archivo.getName()));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(vista,
                            "Error al leer el archivo:\n" + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                    vista.mostrarEstado("Error al cargar el archivo.");
                }
            }
        };
        worker.execute();
    }

    public void ordenar(int columna) {
        if (modelo.getTamano() == 0) {
            JOptionPane.showMessageDialog(vista,
                    "Primero cargue un archivo CSV.", "Aviso",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        vista.mostrarEstado("Ordenando...");

        SwingWorker<Long, Void> worker = new SwingWorker<>() {
            @Override
            protected Long doInBackground() {
                return modelo.ordenar(columna);
            }

            @Override
            protected void done() {
                try {
                    long ms = get();
                    columnaOrdenada = columna;
                    vista.actualizarTabla(modelo.getPredios());
                    vista.mostrarEstado(String.format(
                            "✔ Ordenado por '%s' en %d ms  (Quicksort Hoare)",
                            nombreColumna(columna), ms));
                } catch (Exception ex) {
                    vista.mostrarEstado("Error al ordenar.");
                }
            }
        };
        worker.execute();
    }

    public void buscar(String texto, int columna) {
        if (modelo.getTamano() == 0) {
            JOptionPane.showMessageDialog(vista,
                    "Primero cargue un archivo CSV.", "Aviso",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        if (texto == null || texto.trim().isEmpty()) {
            vista.actualizarTabla(modelo.getPredios());
            vista.mostrarEstado("Búsqueda vacía – mostrando todos los registros.");
            return;
        }

        if (columnaOrdenada != columna) {
            vista.mostrarEstado("Ordenando primero por '" + nombreColumna(columna) + "'...");
            long msOrd = modelo.ordenar(columna);
            columnaOrdenada = columna;
            vista.mostrarEstado("Ordenado en " + msOrd + " ms. Buscando...");
        }

        ResultadoBusqueda resultado = modelo.buscarBinario(texto, columna);

        vista.actualizarTabla(resultado.getPredios());
        vista.mostrarEstado(String.format(
                "Búsqueda binaria por '%s' = \"%s\"  →  %,d resultado(s) en %d ms",
                nombreColumna(columna), texto,
                resultado.getPredios().size(),
                resultado.getTiempoMs()));
    }


    public static String nombreColumna(int col) {
        switch (col) {
            case 0: return "NPN";
            case 1: return "Municipio";
            case 2: return "Dirección";
            case 3: return "Ficha";
            default: return "NPN";
        }
    }
}
