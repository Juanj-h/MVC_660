package Vistas;

import modelo.dto.ClienteDTO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Vista 5 – Formulario para crear o editar un cliente.
 */
public class VentanaFormCliente extends JDialog {

    private JTextField    txtNombre, txtApellido, txtEdad, txtTelefono;
    private JComboBox<String> cmbTipo;
    private JButton       btnGuardar, btnCancelar;
    private boolean       esEdicion = false;
    private int           idEdicion = 0;

    public VentanaFormCliente(JFrame padre) {
        super(padre, "Cliente", true);
        initComponents();
    }

    private void initComponents() {
        setSize(400, 340);
        setLocationRelativeTo(getParent());
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(245, 245, 252));

        // Header dinámico
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 10));
        header.setBackground(new Color(46, 204, 113));
        JLabel lblTitulo = new JLabel("👤 Datos del Cliente");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        header.add(lblTitulo);

        // Formulario
        JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));

        txtNombre   = campo(); txtApellido = campo();
        txtEdad     = campo(); txtTelefono = campo();
        cmbTipo     = new JComboBox<>(new String[]{"Sin tipo","A","B","C"});
        cmbTipo.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        form.add(lbl("Nombre:"));       form.add(txtNombre);
        form.add(lbl("Apellido:"));     form.add(txtApellido);
        form.add(lbl("Edad:"));         form.add(txtEdad);
        form.add(lbl("Teléfono:"));     form.add(txtTelefono);
        form.add(lbl("Tipo (A/B/C):")); form.add(cmbTipo);

        // Botones
        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        panelBtn.setBackground(new Color(235, 235, 245));
        btnGuardar  = boton("💾 Guardar",   new Color(46, 204, 113));
        btnCancelar = boton("✖ Cancelar",  new Color(231, 76, 60));
        panelBtn.add(btnGuardar); panelBtn.add(btnCancelar);

        root.add(header,   BorderLayout.NORTH);
        root.add(form,     BorderLayout.CENTER);
        root.add(panelBtn, BorderLayout.SOUTH);
        add(root);
    }

    // ── Cargar datos para edición ─────────────────────────────────────────────
    public void cargarCliente(ClienteDTO c) {
        esEdicion = true;
        idEdicion = c.getId();
        txtNombre.setText(c.getNombre());
        txtApellido.setText(c.getApellido());
        txtEdad.setText(String.valueOf(c.getEdad()));
        txtTelefono.setText(c.getTelefono());
        if (c.getTipo() != null) cmbTipo.setSelectedItem(c.getTipo());
        else cmbTipo.setSelectedIndex(0);
        setTitle("Editar Cliente");
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public String getNombre()    { return txtNombre.getText().trim(); }
    public String getApellido()  { return txtApellido.getText().trim(); }
    public String getEdadStr()   { return txtEdad.getText().trim(); }
    public String getTelefono()  { return txtTelefono.getText().trim(); }
    public String getTipo() {
        String s = (String) cmbTipo.getSelectedItem();
        return "Sin tipo".equals(s) ? null : s;
    }
    public boolean isEdicion()   { return esEdicion; }
    public int getIdEdicion()    { return idEdicion; }

    public void mostrarError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE); }

    public void addGuardarListener (ActionListener al) { btnGuardar.addActionListener(al); }
    public void addCancelarListener(ActionListener al) { btnCancelar.addActionListener(al); }

    // ── Helpers ───────────────────────────────────────────────────────────────
    private JTextField campo() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return tf;
    }
    private JLabel lbl(String t) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return l;
    }
    private JButton boton(String t, Color bg) {
        JButton b = new JButton(t);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false); b.setBorderPainted(false);
        b.setPreferredSize(new Dimension(130, 34));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }
}