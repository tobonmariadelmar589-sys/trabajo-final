package com.catastro.view;

import com.catastro.controller.PredioController;
import com.catastro.model.Predio;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;


public class VentanaPrincipal extends JFrame {

    // ─── Componentes ──────────────────────────────────────────────────────────
    private final JTable tabla;
    private final DefaultTableModel modeloTabla;
    private final JLabel lblEstado;
    private final JLabel lblContador;
    private final JTextField txtBusqueda;
    private final JComboBox<String> cmbColumna;
    private final JButton btnCargar;
    private final JButton btnOrdenar;
    private final JButton btnBuscar;
    private final JButton btnLimpiar;

    private static final String[] COLUMNAS = { "#", "NPN", "Municipio", "Dirección", "Ficha" };
    private static final String[] COLUMNAS_BUSQUEDA = { "NPN", "Municipio", "Dirección", "Ficha" };

    public VentanaPrincipal(PredioController controller) {

        setTitle("Ordenamiento Predios – Catastro Antioquia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 680);
        setLocationRelativeTo(null);

        modeloTabla = new DefaultTableModel(COLUMNAS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tabla.setRowHeight(22);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.setFont(new Font("Consolas", Font.PLAIN, 12));
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        tabla.getColumnModel().getColumn(0).setPreferredWidth(60);   // #
        tabla.getColumnModel().getColumn(1).setPreferredWidth(310);  // NPN
        tabla.getColumnModel().getColumn(2).setPreferredWidth(120);  // Municipio
        tabla.getColumnModel().getColumn(3).setPreferredWidth(340);  // Dirección
        tabla.getColumnModel().getColumn(4).setPreferredWidth(100);  // Ficha

        JScrollPane scrollTabla = new JScrollPane(tabla);

        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        panelSuperior.setBackground(new Color(34, 45, 65));

        btnCargar = boton("📂 Cargar CSV", new Color(52, 152, 219));
        btnOrdenar = boton("⬆ Ordenar", new Color(39, 174, 96));

        cmbColumna = new JComboBox<>(COLUMNAS_BUSQUEDA);
        cmbColumna.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbColumna.setPreferredSize(new Dimension(120, 30));

        txtBusqueda = new JTextField(20);
        txtBusqueda.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtBusqueda.setPreferredSize(new Dimension(200, 30));
        txtBusqueda.setToolTipText("Búsqueda parcial (prefijo)");

        btnBuscar = boton("🔍 Buscar", new Color(155, 89, 182));
        btnLimpiar = boton("✖ Limpiar", new Color(192, 57, 43));

        panelSuperior.add(btnCargar);
        panelSuperior.add(new JSeparator(SwingConstants.VERTICAL));
        panelSuperior.add(colorLabel("Columna:"));
        panelSuperior.add(cmbColumna);
        panelSuperior.add(btnOrdenar);
        panelSuperior.add(new JSeparator(SwingConstants.VERTICAL));
        panelSuperior.add(colorLabel("Buscar:"));
        panelSuperior.add(txtBusqueda);
        panelSuperior.add(btnBuscar);
        panelSuperior.add(btnLimpiar);

        JPanel panelInferior = new JPanel(new BorderLayout(8, 0));
        panelInferior.setBackground(new Color(44, 62, 80));
        panelInferior.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));

        lblEstado = new JLabel("Cargue un archivo CSV para comenzar.");
        lblEstado.setForeground(Color.WHITE);
        lblEstado.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        lblContador = new JLabel("0 registros");
        lblContador.setForeground(new Color(189, 195, 199));
        lblContador.setFont(new Font("Segoe UI", Font.BOLD, 12));

        panelInferior.add(lblEstado, BorderLayout.CENTER);
        panelInferior.add(lblContador, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(panelSuperior, BorderLayout.NORTH);
        add(scrollTabla, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);

        btnCargar.addActionListener(e -> controller.cargarArchivo());

        btnOrdenar.addActionListener(e ->
                controller.ordenar(cmbColumna.getSelectedIndex()));

        btnBuscar.addActionListener(e ->
                controller.buscar(txtBusqueda.getText(), cmbColumna.getSelectedIndex()));

        txtBusqueda.addActionListener(e ->
                controller.buscar(txtBusqueda.getText(), cmbColumna.getSelectedIndex()));

        btnLimpiar.addActionListener(e -> {
            txtBusqueda.setText("");
            controller.buscar("", cmbColumna.getSelectedIndex());
        });

        UIManager.put("Table.selectionBackground", new Color(52, 152, 219));
        UIManager.put("Table.selectionForeground", Color.WHITE);
    }

   
    public void actualizarTabla(List<Predio> lista) {
        modeloTabla.setRowCount(0);
        int fila = 1;
        for (Predio p : lista) {
            modeloTabla.addRow(new Object[]{
                    fila++,
                    p.getNpn(),
                    p.getMunicipio(),
                    p.getDireccion(),
                    p.getFicha()
            });
        }
        lblContador.setText(String.format("%,d registros", lista.size()));
    }

    public void mostrarEstado(String mensaje) {
        lblEstado.setText(mensaje);
    }


    private JButton boton(String texto, Color fondo) {
        JButton btn = new JButton(texto);
        btn.setBackground(fondo);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(140, 30));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            final Color original = fondo;
            @Override public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(original.brighter());
            }
            @Override public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(original);
            }
        });
        return btn;
    }

    private JLabel colorLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return lbl;
    }
}
