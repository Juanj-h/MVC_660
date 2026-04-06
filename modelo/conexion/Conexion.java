package modelo.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Patrón Singleton para la conexión a MySQL.
 */
public class Conexion {

    private static final String URL      = "jdbc:mysql://localhost:3306/don_aparato?useSSL=false&serverTimezone=America/Bogota&allowPublicKeyRetrieval=true";
    private static final String USUARIO  = "root";
    private static final String PASSWORD = "";   // ← cambia si tu MySQL tiene otra contraseña
    private static final String DRIVER   = "com.mysql.cj.jdbc.Driver";

    private static Conexion instancia;
    private Connection connection;

    private Conexion() {
        conectar();
    }

    private void conectar() {
        try {
            Class.forName(DRIVER);
            connection = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("✅ Conexión MySQL establecida.");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver no encontrado: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("❌ Error de conexión: " + e.getMessage());
        }
    }

    public static Conexion getInstancia() {
        if (instancia == null) {
            instancia = new Conexion();
        }
        return instancia;
    }

    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                conectar();
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al verificar conexión: " + e.getMessage());
        }
        return connection;
    }

    public void cerrar() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                instancia = null;
                System.out.println("🔒 Conexión cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar: " + e.getMessage());
        }
    }
}