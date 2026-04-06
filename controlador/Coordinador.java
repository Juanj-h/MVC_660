package controlador;

import javax.swing.SwingUtilities;

/**
 * Coordinador: punto de orquestación entre vistas y lógica.
 * Delega toda la funcionalidad a {@link Aplicacion}.
 * Si en el futuro se requieren múltiples módulos, el Coordinador
 * distribuye las responsabilidades entre distintas Aplicaciones.
 */
public class Coordinador {

    private final Aplicacion aplicacion;

    public Coordinador() {
        this.aplicacion = new Aplicacion();
    }

    /**
     * Arranca el sistema en el hilo de eventos de Swing.
     */
    public void iniciarSistema() {
        SwingUtilities.invokeLater(aplicacion::iniciar);
    }

    // ── Métodos de navegación expuestos al Principal ───────────────────────────

    public void irALogin()          { aplicacion.mostrarLogin(); }
    public void irAMenuPrincipal()  { aplicacion.mostrarMenuPrincipal(); }
    public void irACompra()         { aplicacion.mostrarCompra(); }
    public void irAClientes()       { aplicacion.mostrarClientes(); }
    public void irAProductos()      { aplicacion.mostrarProductos(); }
    public void irAHistorial()      { aplicacion.mostrarHistorial(); }
}