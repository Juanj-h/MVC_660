package modelo.dto;

import java.sql.Timestamp;

/**
 * DTO que representa el resultado de una compra.
 */
public class CompraDTO {

    private int       id;
    private ClienteDTO cliente;
    private ProductoDTO producto;
    private int       cantidad;
    private double    precioTotal;    // cantidad * valorUnitario (sin descuento)
    private double    descuentoPct;   // 0, 10, 20 o 40
    private double    precioReal;     // lo que realmente paga
    private Timestamp fecha;

    public CompraDTO() {}

    // ── Getters y Setters ──────────────────────────────────────────────────────

    public int getId()                            { return id; }
    public void setId(int id)                     { this.id = id; }

    public ClienteDTO getCliente()                { return cliente; }
    public void setCliente(ClienteDTO c)          { this.cliente = c; }

    public ProductoDTO getProducto()              { return producto; }
    public void setProducto(ProductoDTO p)        { this.producto = p; }

    public int getCantidad()                      { return cantidad; }
    public void setCantidad(int cantidad)         { this.cantidad = cantidad; }

    public double getPrecioTotal()                { return precioTotal; }
    public void setPrecioTotal(double pt)         { this.precioTotal = pt; }

    public double getDescuentoPct()               { return descuentoPct; }
    public void setDescuentoPct(double d)         { this.descuentoPct = d; }

    public double getPrecioReal()                 { return precioReal; }
    public void setPrecioReal(double pr)          { this.precioReal = pr; }

    public Timestamp getFecha()                   { return fecha; }
    public void setFecha(Timestamp fecha)         { this.fecha = fecha; }

    /** Descripción del descuento para mostrar en pantalla */
    public String getDescripcionDescuento() {
        if (descuentoPct == 0) return "No se le realiza descuento";
        return descuentoPct + "% (Tipo " + cliente.getTipo() + ")";
    }
}