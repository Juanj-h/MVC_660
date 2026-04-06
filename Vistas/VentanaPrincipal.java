package Vistas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Vista 2 – Menú principal (Dashboard) de DON APARATO.
 */
public class VentanaPrincipal extends JFrame {

    private JButton btnCompra;
    private JButton btnClientes;
    private JButton btnProductos;
    private JButton btnHistorial;
    private JButton btnUsuarioInfo;
    private JButton btnSalir;
    private JLabel  lblBienvenida;

    public VentanaPrincipal() {
        initComponents();
    }

    private void initComponents() {
        setTitle("DON APARATO – Menú Principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel raíz
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(245, 245, 252));

        // ── HEADER ───────────────────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(20, 20, 60));
        header.setBorder(BorderFactory.createEmptyBorder(18, 28, 18, 28));

        JLabel lblTitulo = new JLabel("🏪 DON APARATO");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(255, 200, 50));

        lblBienvenida = new JLabel("Bienvenido");
        lblBienvenida.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblBienvenida.setForeground(Color.LIGHT_GRAY);

        header.add(lblTitulo,    BorderLayout.WEST);
        header.add(lblBienvenida, BorderLayout.EAST);

        // ── GRID DE BOTONES ───────────────────────────────────────────────────
        JPanel panelBotones = new JPanel(new GridLayout(2, 3, 18, 18));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(35, 50, 35, 50));
        panelBotones.setBackground(new Color(245, 245, 252));

        btnCompra      = crearBotonMenu("🛒", "Nueva Compra",    new Color(52, 152, 219));
        btnClientes    = crearBotonMenu("👥", "Clientes",        new Color(46, 204, 113));
        btnProductos   = crearBotonMenu("📦", "Productos",       new Color(155, 89, 182));
        btnHistorial   = crearBotonMenu("📋", "Historial Ventas",new Color(230, 126, 34));
        btnUsuarioInfo = crearBotonMenu("ℹ️", "Datos Usuario",   new Color(26, 188, 156));
        btnSalir       = crearBotonMenu("🚪", "Cerrar Sesión",   new Color(231, 76, 60));

        panelBotones.add(btnCompra);
        panelBotones.add(btnClientes);
        panelBotones.add(btnProductos);
        panelBotones.add(btnHistorial);
        panelBotones.add(btnUsuarioInfo);
        panelBotones.add(btnSalir);

        // ── PIE ───────────────────────────────────────────────────────────────
        JLabel lblPie = new JLabel("Tienda de Electrodomésticos – Sistema v1.0", SwingConstants.CENTER);
        lblPie.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblPie.setForeground(Color.GRAY);
        lblPie.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        root.add(header,       BorderLayout.NORTH);
        root.add(panelBotones, BorderLayout.CENTER);
        root.add(lblPie,       BorderLayout.SOUTH);
        add(root);
    }

    private JButton crearBotonMenu(String icono, String texto, Color color) {
        JButton btn = new JButton("<html><center>" + icono + "<br><b>" + texto + "</b></center></html>");
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        return btn;
    }

    // ── Accesores para el coordinador ─────────────────────────────────────────
    public void setBienvenida(String texto) { lblBienvenida.setText(texto); }

    public void addCompraListener     (ActionListener al) { btnCompra.addActionListener(al); }
    public void addClientesListener   (ActionListener al) { btnClientes.addActionListener(al); }
    public void addProductosListener  (ActionListener al) { btnProductos.addActionListener(al); }
    public void addHistorialListener  (ActionListener al) { btnHistorial.addActionListener(al); }
    public void addUsuarioInfoListener(ActionListener al) { btnUsuarioInfo.addActionListener(al); }
    public void addSalirListener      (ActionListener al) { btnSalir.addActionListener(al); }
}