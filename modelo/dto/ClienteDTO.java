package modelo.dto;

/**
 * DTO que representa un cliente de Don Aparato.
 * tipo puede ser "A", "B", "C" o null (sin tipo).
 */
public class ClienteDTO {

    private int    id;
    private String nombre;
    private String apellido;
    private int    edad;
    private String telefono;
    private String tipo;   // "A", "B", "C" o null
    private boolean activo;

    public ClienteDTO() {}

    public ClienteDTO(String nombre, String apellido, int edad, String telefono, String tipo) {
        this.nombre   = nombre;
        this.apellido = apellido;
        this.edad     = edad;
        this.telefono = telefono;
        this.tipo     = (tipo != null && !tipo.trim().isEmpty()) ? tipo.trim().toUpperCase() : null;
        this.activo   = true;
    }

    // ── Getters y Setters ──────────────────────────────────────────────────────

    public int getId()                    { return id; }
    public void setId(int id)             { this.id = id; }

    public String getNombre()             { return nombre; }
    public void setNombre(String n)       { this.nombre = n; }

    public String getApellido()           { return apellido; }
    public void setApellido(String a)     { this.apellido = a; }

    public String getNombreCompleto()     { return nombre + " " + apellido; }

    public int getEdad()                  { return edad; }
    public void setEdad(int edad)         { this.edad = edad; }

    public String getTelefono()           { return telefono; }
    public void setTelefono(String t)     { this.telefono = t; }

    public String getTipo()               { return tipo; }
    public void setTipo(String tipo) {
        this.tipo = (tipo != null && !tipo.trim().isEmpty()) ? tipo.trim().toUpperCase() : null;
    }

    public boolean isActivo()             { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public boolean tieneTipo()            { return tipo != null && !tipo.isEmpty(); }

    @Override
    public String toString() {
        return id + " - " + getNombreCompleto() + (tieneTipo() ? " [Tipo " + tipo + "]" : " [Sin tipo]");
    }
}