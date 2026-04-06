package modelo.procesos;

import modelo.dao.ClienteDAO;
import modelo.dao.CompraDAO;
import modelo.dao.ProductoDAO;
import modelo.dto.ClienteDTO;
import modelo.dto.CompraDTO;
import modelo.dto.ProductoDTO;

import java.util.List;

/**
 * Capa de lógica de negocio.
 * Aquí se aplican las reglas del parcial:
 *   Tipo A → 40% de descuento
 *   Tipo B → 20% de descuento
 *   Tipo C → 10% de descuento
 *   Sin tipo → sin descuento
 */
public class Procesos {

    private final ClienteDAO  clienteDAO  = new ClienteDAO();
    private final ProductoDAO productoDAO = new ProductoDAO();
    private final CompraDAO   compraDAO   = new CompraDAO();

    // ══════════════════════════════════════════════════════════════════════════
    //  REGLA DE NEGOCIO PRINCIPAL
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Calcula el porcentaje de descuento según el tipo de cliente.
     */
    public double calcularDescuentoPct(String tipo) {
        if (tipo == null) return 0;
        return switch (tipo.toUpperCase()) {
            case "A" -> 40.0;
            case "B" -> 20.0;
            case "C" -> 10.0;
            default  ->  0.0;
        };
    }

    /**
     * Realiza y persiste una compra completa.
     * Retorna el CompraDTO con todos los valores calculados, o null si hay error.
     */
    public CompraDTO realizarCompra(ClienteDTO cliente, String nombreProducto,
                                    double valorUnitario, int cantidad) {
        // 1. Persistir o recuperar el cliente
        if (cliente.getId() == 0) {
            boolean ok = clienteDAO.guardar(cliente);
            if (!ok) return null;
        }

        // 2. Crear / persistir el producto
        ProductoDTO producto = new ProductoDTO(nombreProducto, valorUnitario);
        productoDAO.guardar(producto);

        // 3. Calcular montos
        double precioTotal   = valorUnitario * cantidad;
        double descuentoPct  = calcularDescuentoPct(cliente.getTipo());
        double montoDescuento = precioTotal * (descuentoPct / 100.0);
        double precioReal    = precioTotal - montoDescuento;

        // 4. Armar y guardar la compra
        CompraDTO compra = new CompraDTO();
        compra.setCliente    (cliente);
        compra.setProducto   (producto);
        compra.setCantidad   (cantidad);
        compra.setPrecioTotal(precioTotal);
        compra.setDescuentoPct(descuentoPct);
        compra.setPrecioReal (precioReal);

        boolean guardado = compraDAO.guardar(compra);
        return guardado ? compra : null;
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  CLIENTES
    // ══════════════════════════════════════════════════════════════════════════

    public boolean guardarCliente(ClienteDTO c)           { return clienteDAO.guardar(c); }
    public boolean actualizarCliente(ClienteDTO c)        { return clienteDAO.actualizar(c); }
    public boolean eliminarCliente(int id)                { return clienteDAO.eliminar(id); }
    public List<ClienteDTO> listarClientes()              { return clienteDAO.listarTodos(); }
    public ClienteDTO buscarClientePorId(int id)          { return clienteDAO.buscarPorId(id); }
    public List<ClienteDTO> buscarClientePorNombre(String t) { return clienteDAO.buscarPorNombre(t); }

    // ══════════════════════════════════════════════════════════════════════════
    //  PRODUCTOS
    // ══════════════════════════════════════════════════════════════════════════

    public boolean guardarProducto(ProductoDTO p)         { return productoDAO.guardar(p); }
    public boolean actualizarProducto(ProductoDTO p)      { return productoDAO.actualizar(p); }
    public boolean eliminarProducto(int id)               { return productoDAO.eliminar(id); }
    public List<ProductoDTO> listarProductos()            { return productoDAO.listarTodos(); }
    public ProductoDTO buscarProductoPorId(int id)        { return productoDAO.buscarPorId(id); }

    // ══════════════════════════════════════════════════════════════════════════
    //  COMPRAS
    // ══════════════════════════════════════════════════════════════════════════

    public List<CompraDTO> listarCompras()                { return compraDAO.listarTodas(); }
    public List<CompraDTO> listarComprasPorCliente(int id){ return compraDAO.listarPorCliente(id); }

    // ══════════════════════════════════════════════════════════════════════════
    //  VALIDACIONES
    // ══════════════════════════════════════════════════════════════════════════

    public String validarCamposCliente(String nombre, String apellido,
                                       String edadStr, String telefono) {
        if (nombre.isBlank())    return "El nombre es obligatorio.";
        if (apellido.isBlank())  return "El apellido es obligatorio.";
        if (telefono.isBlank())  return "El teléfono es obligatorio.";
        try {
            int edad = Integer.parseInt(edadStr.trim());
            if (edad < 1 || edad > 120) return "Edad inválida.";
        } catch (NumberFormatException e) {
            return "La edad debe ser un número entero.";
        }
        return null; // null = sin error
    }

    public String validarCamposProducto(String nombre, String valorStr, String cantidadStr) {
        if (nombre.isBlank()) return "El nombre del producto es obligatorio.";
        try {
            double valor = Double.parseDouble(valorStr.replace(",", ".").trim());
            if (valor <= 0) return "El valor unitario debe ser mayor a cero.";
        } catch (NumberFormatException e) {
            return "El valor unitario debe ser un número.";
        }
        try {
            int cantidad = Integer.parseInt(cantidadStr.trim());
            if (cantidad <= 0) return "La cantidad debe ser mayor a cero.";
        } catch (NumberFormatException e) {
            return "La cantidad debe ser un número entero.";
        }
        return null;
    }
}