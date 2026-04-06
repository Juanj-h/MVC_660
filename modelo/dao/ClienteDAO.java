package modelo.dao;

import modelo.conexion.Conexion;
import modelo.dto.ClienteDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    private Connection conn() {
        return Conexion.getInstancia().getConnection();
    }

    // ── GUARDAR ───────────────────────────────────────────────────────────────
    public boolean guardar(ClienteDTO c) {
        String sql = "INSERT INTO clientes (nombre, apellido, edad, telefono, tipo) VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellido());
            ps.setInt   (3, c.getEdad());
            ps.setString(4, c.getTelefono());
            if (c.getTipo() != null) ps.setString(5, c.getTipo());
            else                     ps.setNull(5, Types.CHAR);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                ResultSet ks = ps.getGeneratedKeys();
                if (ks.next()) c.setId(ks.getInt(1));
            }
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error guardar cliente: " + e.getMessage());
            return false;
        }
    }

    // ── ACTUALIZAR ────────────────────────────────────────────────────────────
    public boolean actualizar(ClienteDTO c) {
        String sql = "UPDATE clientes SET nombre=?,apellido=?,edad=?,telefono=?,tipo=? WHERE id=?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellido());
            ps.setInt   (3, c.getEdad());
            ps.setString(4, c.getTelefono());
            if (c.getTipo() != null) ps.setString(5, c.getTipo());
            else                     ps.setNull(5, Types.CHAR);
            ps.setInt(6, c.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error actualizar cliente: " + e.getMessage());
            return false;
        }
    }

    // ── ELIMINAR LÓGICO ───────────────────────────────────────────────────────
    public boolean eliminar(int id) {
        String sql = "UPDATE clientes SET activo=0 WHERE id=?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error eliminar cliente: " + e.getMessage());
            return false;
        }
    }

    // ── LISTAR TODOS ──────────────────────────────────────────────────────────
    public List<ClienteDTO> listarTodos() {
        List<ClienteDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes WHERE activo=1 ORDER BY nombre";
        try (Statement st = conn().createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            System.err.println("Error listar clientes: " + e.getMessage());
        }
        return lista;
    }

    // ── BUSCAR POR ID ─────────────────────────────────────────────────────────
    public ClienteDTO buscarPorId(int id) {
        String sql = "SELECT * FROM clientes WHERE id=? AND activo=1";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapear(rs);
        } catch (SQLException e) {
            System.err.println("Error buscar cliente: " + e.getMessage());
        }
        return null;
    }

    // ── BUSCAR POR NOMBRE ─────────────────────────────────────────────────────
    public List<ClienteDTO> buscarPorNombre(String texto) {
        List<ClienteDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes WHERE (nombre LIKE ? OR apellido LIKE ?) AND activo=1";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            System.err.println("Error buscar: " + e.getMessage());
        }
        return lista;
    }

    // ── MAPEAR RESULTSET ──────────────────────────────────────────────────────
    private ClienteDTO mapear(ResultSet rs) throws SQLException {
        ClienteDTO c = new ClienteDTO();
        c.setId      (rs.getInt   ("id"));
        c.setNombre  (rs.getString("nombre"));
        c.setApellido(rs.getString("apellido"));
        c.setEdad    (rs.getInt   ("edad"));
        c.setTelefono(rs.getString("telefono"));
        c.setTipo    (rs.getString("tipo"));   // puede ser null
        c.setActivo  (rs.getBoolean("activo"));
        return c;
    }
}