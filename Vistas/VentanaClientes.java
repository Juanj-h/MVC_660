package Vistas;

import modelo.dto.ClienteDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Vista 4 – CRUD de Clientes.
 */
public class VentanaClientes extends JFrame {

    private JTable           tabla;
    private DefaultTableModel modeloTabla;
    private JTextField       txtBuscar;
    private JButton          btnBuscar, btnNuevo, btnEditar, btnEliminar, btnVolver;
    private JLabel           lblTotal;

    public VentanaClientes() {
        initComponents();
    }

    private void initComponents() {
        setTitle("DON APARATO – Gestión de Clientes");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(780, 520);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(new Color(245, 245, 252));

        // Header
        JPanel header = crearHeader("👥  Gestión de Clientes");
        root.add(header, BorderLayout.NORTH);

        // Barra de búsqueda
        JPanel barBusq = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        barBusq.setBackground(new Color(235, 235, 245));
        JLabel lbl = new JLabel("Buscar:");
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtBuscar = new JTextField(22);
        txtBuscar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnBuscar = boton("🔍 Buscar", new Color(52,152,219));
        lblTotal  = new JLabel("Total: 0");
        lblTotal.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblTotal.setForeground(Color.GRAY);
        barBusq.add(lbl); barBusq.add(txtBuscar); barBusq.add(btnBuscar);
        barBusq.add(Box.createHorizontalStrut(20)); barBusq.add(lblTotal);

        // Tabla
        String[] cols = {"ID","Nombre","Apellido","Edad","Teléfono","Tipo"};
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

        // Panel botones
        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        panelBtn.setBackground(new Color(235, 235, 245));
        btnNuevo   = boton("➕ Nuevo",   new Color(46,204,113));
        btnEditar  = boton("✏️ Editar",  new Color(230,126,34));
        btnEliminar= boton("🗑️ Eliminar",new Color(231,76,60));
        btnVolver  = boton("← Volver",  new Color(127,140,141));
        panelBtn.add(btnNuevo); panelBtn.add(btnEditar); panelBtn.add(btnEliminar); panelBtn.add(btnVolver);

        root.add(barBusq, BorderLayout.BEFORE_FIRST_LINE); // se reorganiza abajo
        JPanel centro = new JPanel(new BorderLayout());
        centro.add(barBusq, BorderLayout.NORTH);
        centro.add(scroll,  BorderLayout.CENTER);
        root.add(centro,   BorderLayout.CENTER);
        root.add(panelBtn, BorderLayout.SOUTH);
        add(root);
    }

    public void cargarTabla(List<ClienteDTO> lista) {
        modeloTabla.setRowCount(0);
        for (ClienteDTO c : lista) {
            modeloTabla.addRow(new Object[]{
                c.getId(), c.getNombre(), c.getApellido(),
                c.getEdad(), c.getTelefono(),
                c.getTipo() != null ? c.getTipo() : "Sin tipo"
            });
        }
        lblTotal.setText("Total: " + lista.size());
    }

    public int getIdSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return -1;
        return (int) modeloTabla.getValueAt(fila, 0);
    }

    public String getTextoBuscar() { return txtBuscar.getText().trim(); }

    public void mostrarError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE); }
    public void mostrarInfo(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Información", JOptionPane.INFORMATION_MESSAGE); }
    public boolean confirmar(String msg) {
        return JOptionPane.showConfirmDialog(this, msg, "Confirmar",
            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION; }

    public void addBuscarListener  (ActionListener al) { btnBuscar.addActionListener(al); }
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
        h.setBackground(new Color(20, 20, 60));
        JLabel l = new JLabel(titulo);
        l.setFont(new Font("Segoe UI", Font.BOLD, 18));
        l.setForeground(new Color(255, 200, 50));
        h.add(l); return h;
    }
}