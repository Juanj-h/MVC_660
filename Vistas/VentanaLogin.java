package Vistas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Vista 1 – Login / Bienvenida al sistema.
 */
public class VentanaLogin extends JFrame {

    private JTextField  txtUsuario;
    private JPasswordField txtPassword;
    private JButton     btnIngresar;
    private JLabel      lblError;

    public VentanaLogin() {
        initComponents();
    }

    private void initComponents() {
        setTitle("DON APARATO – Inicio de Sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 350);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal con fondo oscuro
        JPanel panelMain = new JPanel(new BorderLayout());
        panelMain.setBackground(new Color(30, 30, 60));

        // Header
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(20, 20, 50));
        panelHeader.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        JLabel lblTitulo = new JLabel("🏪 DON APARATO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(255, 200, 50));
        JLabel lblSub = new JLabel("Sistema de Ventas", SwingConstants.CENTER);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(Color.LIGHT_GRAY);
        panelHeader.setLayout(new BoxLayout(panelHeader, BoxLayout.Y_AXIS));
        lblTitulo.setAlignmentX(CENTER_ALIGNMENT);
        lblSub.setAlignmentX(CENTER_ALIGNMENT);
        panelHeader.add(lblTitulo);
        panelHeader.add(Box.createVerticalStrut(4));
        panelHeader.add(lblSub);

        // Panel form
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(new Color(30, 30, 60));
        panelForm.setBorder(BorderFactory.createEmptyBorder(15, 40, 15, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 4, 6, 4);

        JLabel lblU = crearLabel("Usuario:");
        txtUsuario  = crearTextField();
        JLabel lblP = crearLabel("Contraseña:");
        txtPassword = new JPasswordField();
        estilizarCampo(txtPassword);

        btnIngresar = new JButton("INGRESAR");
        btnIngresar.setBackground(new Color(255, 180, 0));
        btnIngresar.setForeground(new Color(20, 20, 50));
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnIngresar.setFocusPainted(false);
        btnIngresar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnIngresar.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));

        lblError = new JLabel(" ", SwingConstants.CENTER);
        lblError.setForeground(new Color(255, 80, 80));
        lblError.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        gbc.gridx=0; gbc.gridy=0; panelForm.add(lblU, gbc);
        gbc.gridy=1;              panelForm.add(txtUsuario, gbc);
        gbc.gridy=2;              panelForm.add(lblP, gbc);
        gbc.gridy=3;              panelForm.add(txtPassword, gbc);
        gbc.gridy=4; gbc.insets = new Insets(14,4,4,4);
                                  panelForm.add(btnIngresar, gbc);
        gbc.gridy=5; gbc.insets = new Insets(2,4,4,4);
                                  panelForm.add(lblError, gbc);

        // Pie
        JLabel lblPie = new JLabel("Usuario: admin  |  Contraseña: admin", SwingConstants.CENTER);
        lblPie.setForeground(new Color(100,100,130));
        lblPie.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblPie.setBorder(BorderFactory.createEmptyBorder(0,0,8,0));

        panelMain.add(panelHeader, BorderLayout.NORTH);
        panelMain.add(panelForm,   BorderLayout.CENTER);
        panelMain.add(lblPie,      BorderLayout.SOUTH);
        add(panelMain);
    }

    // ── helpers de estilo ─────────────────────────────────────────────────────
    private JLabel crearLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setForeground(Color.LIGHT_GRAY);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return lbl;
    }
    private JTextField crearTextField() {
        JTextField tf = new JTextField();
        estilizarCampo(tf);
        return tf;
    }
    private void estilizarCampo(JTextField tf) {
        tf.setBackground(new Color(50, 50, 80));
        tf.setForeground(Color.WHITE);
        tf.setCaretColor(Color.WHITE);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80,80,120)),
            BorderFactory.createEmptyBorder(5,8,5,8)));
    }

    // ── accesores para el controlador ─────────────────────────────────────────
    public String getUsuario()   { return txtUsuario.getText().trim(); }
    public String getPassword()  { return new String(txtPassword.getPassword()); }
    public void setError(String msg) { lblError.setText(msg); }
    public void limpiar() { txtUsuario.setText(""); txtPassword.setText(""); lblError.setText(" "); }

    public void addLoginListener(ActionListener al) { btnIngresar.addActionListener(al); }

    // Permitir login con Enter en campo contraseña
    public void setEnterAction(ActionListener al) {
        txtPassword.addActionListener(al);
        txtUsuario.addActionListener(e -> txtPassword.requestFocus());
    }
}