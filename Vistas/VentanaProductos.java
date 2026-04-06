package Vistas;

import modelo.dto.ProductoDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Vista 6 – CRUD de Productos.
 */
public class VentanaProductos extends JFrame {

    private JTable            tabla;
    private DefaultTableModel modeloTabla;
    private JButton           btnNuevo, btnEditar, btnEliminar, btnVolver;
    private JLabel            lblTotal;

    public VentanaProductos() { initComponents(); }

    private void initComponents() {
        setTitle("DON APARATO – Gestión de Productos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 460);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(245,245,252));

        JPanel header = crearHeader("📦  Gestión de Productos");
        root.add(header, BorderLayout.NORTH);

        // Tabla
        String[] cols = {"ID","Nombre del Producto","Valor Unitario ($)"};
        modeloTabla = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setRowHeight(26);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabla.setSelectionBackground(new Color(200, 220, 255));
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scroll = new JScrollPane(tabla);

        lblTotal = new JLabel("Total: 0");
        lblTotal.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblTotal.setForeground(Color.GRAY);
        lblTotal.setBorder(BorderFactory.createEmptyBorder(4,10,4,0));

        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        panelBtn.setBackground(new Color(235,235,245));
        btnNuevo    = boton("➕ Nuevo",   new Color(46,204,113));
        btnEditar   = boton("✏️ Editar",  new Color(230,126,34));
        btnEliminar = boton("🗑️ Eliminar",new Color(231,76,60));
        btnVolver   = boton("← Volver",  new Color(127,140,141));
        panelBtn.add(btnNuevo); panelBtn.add(btnEditar);
        panelBtn.add(btnEliminar); panelBtn.add(btnVolver);

        JPanel centro = new JPanel(new BorderLayout());
        centro.add(lblTotal, BorderLayout.NORTH);
        centro.add(scroll,   BorderLayout.CENTER);

        root.add(centro,   BorderLayout.CENTER);
        root.add(panelBtn, BorderLayout.SOUTH);
        add(root);
    }

    public void cargarTabla(List<ProductoDTO> lista) {
        modeloTabla.setRowCount(0);
        for (ProductoDTO p : lista) {
            modeloTabla.addRow(new Object[]{
                p.getId(), p.getNombre(),
                String.format("%,.0f", p.getValorUnitario())
            });
        }
        lblTotal.setText("Total: " + lista.size());
    }

    public int getIdSeleccionado() {
        int fila = tabla.getSelectedRow();
        return fila < 0 ? -1 : (int) modeloTabla.getValueAt(fila, 0);
    }

    public void mostrarError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE); }
    public void mostrarInfo(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Información", JOptionPane.INFORMATION_MESSAGE); }
    public boolean confirmar(String msg) {
        return JOptionPane.showConfirmDialog(this, msg, "Confirmar",
            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION; }

    public void addNuevoListener   (ActionListener al) { btnNuevo.addActionListener(al); }
    public void addEditarListener  (ActionListener al) { btnEditar.addActionListener(al); }
    public void addEliminarListener(ActionListener al) { btnEliminar.addActionListener(al); }
    public void addVolverListener  (ActionListener al) { btnVolver.addActionListener(al); }

    private JButton boton(String t, Color bg) {
        JButton b = new JButton(t);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false); b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(140, 34));
        return b;
    }
    private JPanel crearHeader(String titulo) {
        JPanel h = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 12));
        h.setBackground(new Color(20,20,60));
        JLabel l = new JLabel(titulo);
        l.setFont(new Font("Segoe UI", Font.BOLD, 18));
        l.setForeground(new Color(255,200,50));
        h.add(l); return h;
    }
}