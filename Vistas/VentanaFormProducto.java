package Vistas;

import modelo.dto.ProductoDTO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Vista 7 – Formulario para crear o editar un producto.
 */
public class VentanaFormProducto extends JDialog {

    private JTextField txtNombre, txtValor;
    private JButton    btnGuardar, btnCancelar;
    private boolean    esEdicion = false;
    private int        idEdicion = 0;

    public VentanaFormProducto(JFrame padre) {
        super(padre, "Producto", true);
        initComponents();
    }

    private void initComponents() {
        setSize(380, 240);
        setLocationRelativeTo(getParent());
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(245, 245, 252));

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 10));
        header.setBackground(new Color(155, 89, 182));
        JLabel lblT = new JLabel("📦 Datos del Producto");
        lblT.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblT.setForeground(Color.WHITE);
        header.add(lblT);

        JPanel form = new JPanel(new GridLayout(2, 2, 8, 10));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        txtNombre = campo(); txtValor = campo();
        form.add(lbl("Nombre:")); form.add(txtNombre);
        form.add(lbl("Valor Unitario ($):")); form.add(txtValor);

        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        panelBtn.setBackground(new Color(235, 235, 245));
        btnGuardar  = boton("💾 Guardar",  new Color(155, 89, 182));
        btnCancelar = boton("✖ Cancelar", new Color(231, 76, 60));
        panelBtn.add(btnGuardar); panelBtn.add(btnCancelar);

        root.add(header,   BorderLayout.NORTH);
        root.add(form,     BorderLayout.CENTER);
        root.add(panelBtn, BorderLayout.SOUTH);
        add(root);
    }

    public void cargarProducto(ProductoDTO p) {
        esEdicion = true; idEdicion = p.getId();
        txtNombre.setText(p.getNombre());
        txtValor.setText(String.valueOf(p.getValorUnitario()));
        setTitle("Editar Producto");
    }

    public String getNombre()    { return txtNombre.getText().trim(); }
    public String getValorStr()  { return txtValor.getText().trim().replace(",","."); }
    public boolean isEdicion()   { return esEdicion; }
    public int getIdEdicion()    { return idEdicion; }

    public void mostrarError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE); }

    public void addGuardarListener (ActionListener al) { btnGuardar.addActionListener(al); }
    public void addCancelarListener(ActionListener al) { btnCancelar.addActionListener(al); }

    private JTextField campo() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13)); return tf;
    }
    private JLabel lbl(String t) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13)); return l;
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