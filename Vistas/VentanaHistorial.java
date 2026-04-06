package Vistas;

import modelo.dto.CompraDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Vista 8 – Historial de todas las compras realizadas.
 */
public class VentanaHistorial extends JFrame {

    private JTable            tabla;
    private DefaultTableModel modeloTabla;
    private JButton           btnRefrescar, btnVolver;
    private JLabel            lblTotal, lblTotalVentas;

    public VentanaHistorial() { initComponents(); }

    private void initComponents() {
        setTitle("DON APARATO – Historial de Ventas");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 500);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(245,245,252));

        JPanel header = crearHeader("📋  Historial de Ventas");
        root.add(header, BorderLayout.NORTH);

        String[] cols = {"#","Cliente","Tipo","Producto","Cant.","Precio Total","Descuento %","Precio Real","Fecha"};
        modeloTabla = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabla.setRowHeight(24);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabla.setSelectionBackground(new Color(200, 220, 255));
        JScrollPane scroll = new JScrollPane(tabla);

        // Barra de resumen
        JPanel barInfo = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 6));
        barInfo.setBackground(new Color(235,235,245));
        lblTotal       = new JLabel("Compras: 0");
        lblTotalVentas = new JLabel("Total vendido: $0");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTotalVentas.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTotalVentas.setForeground(new Color(46,160,70));
        barInfo.add(lblTotal); barInfo.add(new JSeparator(SwingConstants.VERTICAL));
        barInfo.add(lblTotalVentas);

        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        panelBtn.setBackground(new Color(235,235,245));
        btnRefrescar = boton("🔄 Refrescar", new Color(52,152,219));
        btnVolver    = boton("← Volver",    new Color(127,140,141));
        panelBtn.add(btnRefrescar); panelBtn.add(btnVolver);

        JPanel sur = new JPanel(new BorderLayout());
        sur.add(barInfo,   BorderLayout.NORTH);
        sur.add(panelBtn,  BorderLayout.SOUTH);

        root.add(scroll, BorderLayout.CENTER);
        root.add(sur,    BorderLayout.SOUTH);
        add(root);
    }

    public void cargarTabla(List<CompraDTO> lista) {
        modeloTabla.setRowCount(0);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        double sumaTotal = 0;
        int i = 1;
        for (CompraDTO c : lista) {
            String tipo = c.getCliente().getTipo() != null ? "Tipo " + c.getCliente().getTipo() : "Sin tipo";
            String descuento = c.getDescuentoPct() > 0 ? c.getDescuentoPct() + "%" : "Sin descuento";
            modeloTabla.addRow(new Object[]{
                i++,
                c.getCliente().getNombreCompleto(),
                tipo,
                c.getProducto().getNombre(),
                c.getCantidad(),
                "$ " + String.format("%,.0f", c.getPrecioTotal()),
                descuento,
                "$ " + String.format("%,.0f", c.getPrecioReal()),
                c.getFecha() != null ? sdf.format(c.getFecha()) : ""
            });
            sumaTotal += c.getPrecioReal();
        }
        lblTotal.setText("Compras: " + lista.size());
        lblTotalVentas.setText("Total vendido: $ " + String.format("%,.0f", sumaTotal));
    }

    public void mostrarError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE); }

    public void addRefrescarListener(ActionListener al) { btnRefrescar.addActionListener(al); }
    public void addVolverListener   (ActionListener al) { btnVolver.addActionListener(al); }

    private JButton boton(String t, Color bg) {
        JButton b = new JButton(t);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false); b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(145, 34));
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