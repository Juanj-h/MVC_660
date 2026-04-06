package controlador;

import modelo.procesos.Procesos;
import Vistas.*;

/**
 * Aplicacion: crea e interconecta todas las vistas con la lógica de negocio.
 * El Coordinador delega aquí la creación de vistas y sus listeners.
 */
public class Aplicacion {

    private final Procesos procesos = new Procesos();

    // ── Vistas principales ─────────────────────────────────────────────────────
    private VentanaLogin      ventanaLogin;
    private VentanaPrincipal  ventanaPrincipal;

    // Usuario en sesión (simulado: sólo admin/admin en demo)
    private String usuarioActual = "";

    // ═══════════════════════════════════════════════════════════════════════════
    //  ARRANQUE
    // ═══════════════════════════════════════════════════════════════════════════

    public void iniciar() {
        mostrarLogin();
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  LOGIN
    // ═══════════════════════════════════════════════════════════════════════════

    public void mostrarLogin() {
        ventanaLogin = new VentanaLogin();

        ventanaLogin.addLoginListener(e -> {
            String user = ventanaLogin.getUsuario();
            String pass = ventanaLogin.getPassword();

            if (user.isEmpty() || pass.isEmpty()) {
                ventanaLogin.setError("Por favor complete usuario y contraseña.");
                return;
            }
            // Credenciales simples de demo (en producción consultar BD)
            if ("admin".equals(user) && "admin".equals(pass)) {
                usuarioActual = "Administrador";
                ventanaLogin.dispose();
                mostrarMenuPrincipal();
            } else {
                ventanaLogin.setError("Usuario o contraseña incorrectos.");
            }
        });

        ventanaLogin.setEnterAction(e -> ventanaLogin.addLoginListener(null)); // Enter en password
        ventanaLogin.setVisible(true);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  MENÚ PRINCIPAL
    // ═══════════════════════════════════════════════════════════════════════════

    public void mostrarMenuPrincipal() {
        ventanaPrincipal = new VentanaPrincipal();
        ventanaPrincipal.setBienvenida("Bienvenido, " + usuarioActual);

        ventanaPrincipal.addCompraListener    (e -> mostrarCompra());
        ventanaPrincipal.addClientesListener  (e -> mostrarClientes());
        ventanaPrincipal.addProductosListener (e -> mostrarProductos());
        ventanaPrincipal.addHistorialListener (e -> mostrarHistorial());
        ventanaPrincipal.addUsuarioInfoListener(e ->
            javax.swing.JOptionPane.showMessageDialog(ventanaPrincipal,
                "Usuario: " + usuarioActual + "\nRol: Administrador",
                "Mi Perfil", javax.swing.JOptionPane.INFORMATION_MESSAGE));
        ventanaPrincipal.addSalirListener     (e -> {
            ventanaPrincipal.dispose();
            mostrarLogin();
        });

        ventanaPrincipal.setVisible(true);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  NUEVA COMPRA
    // ═══════════════════════════════════════════════════════════════════════════

    public void mostrarCompra() {
        VentanaCompra vc = new VentanaCompra();

        // Botón: Realizar Compra
        vc.addRealizarCompraListener(e -> {
            // Validar cliente
            String errCli = procesos.validarCamposCliente(
                vc.getNombre(), vc.getApellido(), vc.getEdad(), vc.getTelefono());
            if (errCli != null) { vc.mostrarError(errCli); return; }

            // Validar producto
            String errProd = procesos.validarCamposProducto(
                vc.getProducto(), vc.getValorUnitario(), vc.getCantidad());
            if (errProd != null) { vc.mostrarError(errProd); return; }

            // Construir DTO cliente
            modelo.dto.ClienteDTO cliente = new modelo.dto.ClienteDTO(
                vc.getNombre(), vc.getApellido(),
                Integer.parseInt(vc.getEdad()), vc.getTelefono(), vc.getTipo());

            double valor    = Double.parseDouble(vc.getValorUnitario().replace(",","."));
            int    cantidad = Integer.parseInt(vc.getCantidad());

            modelo.dto.CompraDTO compra = procesos.realizarCompra(
                cliente, vc.getProducto(), valor, cantidad);

            if (compra == null) {
                vc.mostrarError("No se pudo registrar la compra. Verifique la base de datos.");
                return;
            }

            // Mostrar resultado en etiquetas (requerimiento del parcial)
            vc.mostrarResultado(
                compra.getCliente().getNombreCompleto(),
                compra.getCliente().getTipo(),
                String.format("%,.0f", compra.getPrecioTotal()),
                compra.getDescripcionDescuento(),
                String.format("%,.0f", compra.getPrecioReal())
            );
        });

        // Botón: Mostrar Datos
        vc.addMostrarDatosListener(e -> {
            if (vc.getNombre().isEmpty() && vc.getApellido().isEmpty()) {
                vc.mostrarError("Los campos se encuentran vacíos.");
                return;
            }
            String edadStr = vc.getEdad();
            int edad = 0;
            try { edad = Integer.parseInt(edadStr); } catch (NumberFormatException ex) {}
            vc.mostrarDatosUsuario(vc.getNombre(), vc.getApellido(),
                edad, vc.getTelefono(), vc.getTipo());
        });

        // Botón: Limpiar
        vc.addLimpiarListener(e -> vc.limpiar());

        // Botón: Volver
        vc.addVolverListener(e -> vc.dispose());

        vc.setVisible(true);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  CLIENTES
    // ═══════════════════════════════════════════════════════════════════════════

    public void mostrarClientes() {
        VentanaClientes vCli = new VentanaClientes();
        vCli.cargarTabla(procesos.listarClientes());

        vCli.addBuscarListener(e -> {
            String txt = vCli.getTextoBuscar();
            if (txt.isEmpty()) vCli.cargarTabla(procesos.listarClientes());
            else               vCli.cargarTabla(procesos.buscarClientePorNombre(txt));
        });

        vCli.addNuevoListener(e -> {
            VentanaFormCliente form = new VentanaFormCliente(null);
            configurarFormCliente(form, vCli);
            form.setVisible(true);
        });

        vCli.addEditarListener(e -> {
            int id = vCli.getIdSeleccionado();
            if (id < 0) { vCli.mostrarError("Seleccione un cliente."); return; }
            modelo.dto.ClienteDTO c = procesos.buscarClientePorId(id);
            if (c == null) { vCli.mostrarError("Cliente no encontrado."); return; }
            VentanaFormCliente form = new VentanaFormCliente(null);
            form.cargarCliente(c);
            configurarFormCliente(form, vCli);
            form.setVisible(true);
        });

        vCli.addEliminarListener(e -> {
            int id = vCli.getIdSeleccionado();
            if (id < 0) { vCli.mostrarError("Seleccione un cliente."); return; }
            if (vCli.confirmar("¿Desea eliminar este cliente?")) {
                boolean ok = procesos.eliminarCliente(id);
                if (ok) vCli.cargarTabla(procesos.listarClientes());
                else    vCli.mostrarError("No se pudo eliminar el cliente.");
            }
        });

        vCli.addVolverListener(e -> vCli.dispose());
        vCli.setVisible(true);
    }

    private void configurarFormCliente(VentanaFormCliente form, VentanaClientes padre) {
        form.addGuardarListener(e -> {
            String err = procesos.validarCamposCliente(
                form.getNombre(), form.getApellido(),
                form.getEdadStr(), form.getTelefono());
            if (err != null) { form.mostrarError(err); return; }

            modelo.dto.ClienteDTO c = new modelo.dto.ClienteDTO(
                form.getNombre(), form.getApellido(),
                Integer.parseInt(form.getEdadStr()),
                form.getTelefono(), form.getTipo());

            boolean ok;
            if (form.isEdicion()) {
                c.setId(form.getIdEdicion());
                ok = procesos.actualizarCliente(c);
            } else {
                ok = procesos.guardarCliente(c);
            }
            if (ok) {
                padre.cargarTabla(procesos.listarClientes());
                form.dispose();
            } else {
                form.mostrarError("No se pudo guardar el cliente.");
            }
        });
        form.addCancelarListener(e -> form.dispose());
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  PRODUCTOS
    // ═══════════════════════════════════════════════════════════════════════════

    public void mostrarProductos() {
        VentanaProductos vProd = new VentanaProductos();
        vProd.cargarTabla(procesos.listarProductos());

        vProd.addNuevoListener(e -> {
            VentanaFormProducto form = new VentanaFormProducto(null);
            configurarFormProducto(form, vProd);
            form.setVisible(true);
        });

        vProd.addEditarListener(e -> {
            int id = vProd.getIdSeleccionado();
            if (id < 0) { vProd.mostrarError("Seleccione un producto."); return; }
            modelo.dto.ProductoDTO p = procesos.buscarProductoPorId(id);
            if (p == null) { vProd.mostrarError("Producto no encontrado."); return; }
            VentanaFormProducto form = new VentanaFormProducto(null);
            form.cargarProducto(p);
            configurarFormProducto(form, vProd);
            form.setVisible(true);
        });

        vProd.addEliminarListener(e -> {
            int id = vProd.getIdSeleccionado();
            if (id < 0) { vProd.mostrarError("Seleccione un producto."); return; }
            if (vProd.confirmar("¿Desea eliminar este producto?")) {
                boolean ok = procesos.eliminarProducto(id);
                if (ok) vProd.cargarTabla(procesos.listarProductos());
                else    vProd.mostrarError("No se pudo eliminar el producto.");
            }
        });

        vProd.addVolverListener(e -> vProd.dispose());
        vProd.setVisible(true);
    }

    private void configurarFormProducto(VentanaFormProducto form, VentanaProductos padre) {
        form.addGuardarListener(e -> {
            String err = procesos.validarCamposProducto(
                form.getNombre(), form.getValorStr(), "1");
            if (err != null) { form.mostrarError(err); return; }

            modelo.dto.ProductoDTO p = new modelo.dto.ProductoDTO(
                form.getNombre(), Double.parseDouble(form.getValorStr()));

            boolean ok;
            if (form.isEdicion()) {
                p.setId(form.getIdEdicion());
                ok = procesos.actualizarProducto(p);
            } else {
                ok = procesos.guardarProducto(p);
            }
            if (ok) {
                padre.cargarTabla(procesos.listarProductos());
                form.dispose();
            } else {
                form.mostrarError("No se pudo guardar el producto.");
            }
        });
        form.addCancelarListener(e -> form.dispose());
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  HISTORIAL
    // ═══════════════════════════════════════════════════════════════════════════

    public void mostrarHistorial() {
        VentanaHistorial vh = new VentanaHistorial();
        vh.cargarTabla(procesos.listarCompras());
        vh.addRefrescarListener(e -> vh.cargarTabla(procesos.listarCompras()));
        vh.addVolverListener(e -> vh.dispose());
        vh.setVisible(true);
    }
}