package Vistas;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Vista 3 – Formulario de compra (requerimiento principal del parcial).
 * Solicita datos del cliente + producto y muestra resultado con descuento.
 */
public class VentanaCompra extends JFrame {

    // ── Campos del cliente ────────────────────────────────────────────────────
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtEdad;
    private JTextField txtTelefono;
    private JComboBox<String> cmbTipo;

    // ── Campos del producto ───────────────────────────────────────────────────
    private JTextField txtProducto;
    private JTextField txtValorUnitario;
    private JTextField txtCantidad;

    // ── Botones ───────────────────────────────────────────────────────────────
    private JButton btnRealizarCompra;
    private JButton btnMostrarDatos;
    private JButton btnLimpiar;
    private JButton btnVolver;

    // ── Etiquetas de resultado ────────────────────────────────────────────────
    private JLabel lblResultNombre;
    private JLabel lblResultTipo;
    private JLabel lblResultPrecioTotal;
    private JLabel lblResultDescuento;
    private JLabel lblResultPrecioReal;
    private JPanel panelResultado;

    public VentanaCompra() {
        initComponents();
    }

    private void initComponents() {
        setTitle("DON APARATO – Realizar Compra");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(680, 680);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(new Color(245, 245, 252));

        // ── HEADER ─────────────────────────────────────────────────────────
        JPanel header = crearHeader("🛒  Nueva Compra");
        root.add(header, BorderLayout.NORTH);

        // ── CENTRO (form + resultado) ───────────────────────────────────────
        JPanel centro = new JPanel();
        centro.setLayout(new BoxLayout(centro, BoxLayout.Y_AXIS));
        centro.setBackground(new Color(245, 245, 252));
        centro.setBorder(BorderFactory.createEmptyBorder(14, 24, 6, 24));

        centro.add(crearPanelCliente());
        centro.add(Box.createVerticalStrut(12));
        centro.add(crearPanelProducto());
        centro.add(Box.createVerticalStrut(12));
        centro.add(crearPanelResultado());

        JScrollPane scroll = new JScrollPane(centro);
        scroll.setBorder(null);
        root.add(scroll, BorderLayout.CENTER);

        // ── BOTONES ────────────────────────────────────────────────────────
        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        panelBtn.setBackground(new Color(235, 235, 245));

        btnRealizarCompra = crearBoton("✅ Realizar Compra", new Color(46, 204, 113));
        btnMostrarDatos   = crearBoton("ℹ️ Mostrar Datos",   new Color(52, 152, 219));
        btnLimpiar        = crearBoton("🧹 Limpiar",         new Color(231, 76, 60));
        btnVolver         = crearBoton("← Volver",           new Color(127, 140, 141));

        panelBtn.add(btnRealizarCompra);
        panelBtn.add(btnMostrarDatos);
        panelBtn.add(btnLimpiar);
        panelBtn.add(btnVolver);

        root.add(panelBtn, BorderLayout.SOUTH);
        add(root);
    }

    private JPanel crearPanelCliente() {
        JPanel p = new JPanel(new GridLayout(5, 2, 8, 6));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(52,152,219), 1),
            " 👤 Datos del Cliente ", TitledBorder.LEFT, TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 12), new Color(52,152,219)));
        p.setBorder(BorderFactory.createCompoundBorder(p.getBorder(),
            BorderFactory.createEmptyBorder(8,12,8,12)));

        txtNombre       = new JTextField();
        txtApellido     = new JTextField();
        txtEdad         = new JTextField();
        txtTelefono     = new JTextField();
        cmbTipo         = new JComboBox<>(new String[]{"Sin tipo","A","B","C"});

        p.add(etiqueta("Nombre:"));       p.add(txtNombre);
        p.add(etiqueta("Apellido:"));     p.add(txtApellido);
        p.add(etiqueta("Edad:"));         p.add(txtEdad);
        p.add(etiqueta("Teléfono:"));     p.add(txtTelefono);
        p.add(etiqueta("Tipo (A/B/C):")); p.add(cmbTipo);
        return p;
    }

    private JPanel crearPanelProducto() {
        JPanel p = new JPanel(new GridLayout(3, 2, 8, 6));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(155,89,182), 1),
            " 📦 Datos del Producto ", TitledBorder.LEFT, TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 12), new Color(155,89,182)));
        p.setBorder(BorderFactory.createCompoundBorder(p.getBorder(),
            BorderFactory.createEmptyBorder(8,12,8,12)));

        txtProducto     = new JTextField();
        txtValorUnitario = new JTextField();
        txtCantidad     = new JTextField();

        p.add(etiqueta("Nombre Producto:"));   p.add(txtProducto);
        p.add(etiqueta("Valor Unitario ($):")); p.add(txtValorUnitario);
        p.add(etiqueta("Cantidad:"));           p.add(txtCantidad);
        return p;
    }

    private JPanel crearPanelResultado() {
        panelResultado = new JPanel(new GridLayout(5, 2, 6, 6));
        panelResultado.setBackground(new Color(230, 245, 255));
        panelResultado.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(26,188,156), 2),
            " 🧾 Resultado de la Compra ", TitledBorder.LEFT, TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 12), new Color(26,188,156)));
        panelResultado.setBorder(BorderFactory.createCompoundBorder(panelResultado.getBorder(),
            BorderFactory.createEmptyBorder(8,12,8,12)));

        lblResultNombre     = resultado(" ");
        lblResultTipo       = resultado(" ");
        lblResultPrecioTotal = resultado(" ");
        lblResultDescuento  = resultado(" ");
        lblResultPrecioReal  = resultado(" ");

        panelResultado.add(etiquetaResultado("Usuario:"));        panelResultado.add(lblResultNombre);
        panelResultado.add(etiquetaResultado("Tipo:"));           panelResultado.add(lblResultTipo);
        panelResultado.add(etiquetaResultado("Precio Total:"));   panelResultado.add(lblResultPrecioTotal);
        panelResultado.add(etiquetaResultado("Descuento:"));      panelResultado.add(lblResultDescuento);
        panelResultado.add(etiquetaResultado("Precio a Pagar:")); panelResultado.add(lblResultPrecioReal);

        return panelResultado;
    }

    // ── Helpers ────────────────────────────────────────────────────────────────
    private JLabel etiqueta(String t) {
        JLabel l = new JLabel(t); l.setFont(new Font("Segoe UI", Font.PLAIN, 13)); return l;
    }
    private JLabel etiquetaResultado(String t) {
        JLabel l = new JLabel(t); l.setFont(new Font("Segoe UI", Font.BOLD, 13)); return l;
    }
    private JLabel resultado(String t) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        l.setForeground(new Color(20, 80, 160));
        return l;
    }
    private JButton crearBoton(String t, Color bg) {
        JButton b = new JButton(t);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false); b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(165, 36));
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

    // ── Getters de los campos ──────────────────────────────────────────────────
    public String getNombre()        { return txtNombre.getText().trim(); }
    public String getApellido()      { return txtApellido.getText().trim(); }
    public String getEdad()          { return txtEdad.getText().trim(); }
    public String getTelefono()      { return txtTelefono.getText().trim(); }
    public String getTipo() {
        String sel = (String) cmbTipo.getSelectedItem();
        return "Sin tipo".equals(sel) ? null : sel;
    }
    public String getProducto()      { return txtProducto.getText().trim(); }
    public String getValorUnitario() { return txtValorUnitario.getText().trim(); }
    public String getCantidad()      { return txtCantidad.getText().trim(); }

    // ── Mostrar resultado ──────────────────────────────────────────────────────
    public void mostrarResultado(String nombre, String tipo, String precioTotal,
                                  String descuento, String precioReal) {
        lblResultNombre.setText(nombre);
        lblResultTipo.setText(tipo != null ? "Tipo " + tipo : "Sin tipo");
        lblResultPrecioTotal.setText("$ " + precioTotal);
        lblResultDescuento.setText(descuento);
        lblResultPrecioReal.setText("$ " + precioReal);
    }

    public void mostrarDatosUsuario(String nombre, String apellido, int edad, String tel, String tipo) {
        JOptionPane.showMessageDialog(this,
            "Nombre:    " + nombre + "\n" +
            "Apellido:  " + apellido + "\n" +
            "Edad:      " + edad + "\n" +
            "Teléfono:  " + tel + "\n" +
            "Tipo:      " + (tipo != null ? tipo : "Sin tipo"),
            "Datos del Usuario", JOptionPane.INFORMATION_MESSAGE);
    }

    public void limpiar() {
        txtNombre.setText("");  txtApellido.setText(""); txtEdad.setText("");
        txtTelefono.setText(""); txtProducto.setText(""); txtValorUnitario.setText("");
        txtCantidad.setText(""); cmbTipo.setSelectedIndex(0);
        lblResultNombre.setText(" "); lblResultTipo.setText(" ");
        lblResultPrecioTotal.setText(" "); lblResultDescuento.setText(" ");
        lblResultPrecioReal.setText(" ");
    }

    public void mostrarError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }
    public void mostrarExito(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    // ── Listeners para el coordinador ─────────────────────────────────────────
    public void addRealizarCompraListener(ActionListener al) { btnRealizarCompra.addActionListener(al); }
    public void addMostrarDatosListener  (ActionListener al) { btnMostrarDatos.addActionListener(al); }
    public void addLimpiarListener       (ActionListener al) { btnLimpiar.addActionListener(al); }
    public void addVolverListener        (ActionListener al) { btnVolver.addActionListener(al); }
}