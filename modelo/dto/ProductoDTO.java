package modelo.dto;

/**
 * DTO que representa un producto de la tienda.
 */
public class ProductoDTO {

    private int    id;
    private String nombre;
    private double valorUnitario;
    private boolean activo;

    public ProductoDTO() {}

    public ProductoDTO(String nombre, double valorUnitario) {
        this.nombre        = nombre;
        this.valorUnitario = valorUnitario;
        this.activo        = true;
    }

    public int getId()                        { return id; }
    public void setId(int id)                 { this.id = id; }

    public String getNombre()                 { return nombre; }
    public void setNombre(String nombre)      { this.nombre = nombre; }

    public double getValorUnitario()          { return valorUnitario; }
    public void setValorUnitario(double v)    { this.valorUnitario = v; }

    public boolean isActivo()                 { return activo; }
    public void setActivo(boolean activo)     { this.activo = activo; }

    @Override
    public String toString()                  { return id + " - " + nombre; }
}