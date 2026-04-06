package modelo.dao;

import modelo.conexion.Conexion;
import modelo.dto.ProductoDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    private Connection conn() { return Conexion.getInstancia().getConnection(); }

    public boolean guardar(ProductoDTO p) {
        String sql = "INSERT INTO productos (nombre, valor_unitario) VALUES (?,?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getValorUnitario());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                ResultSet ks = ps.getGeneratedKeys();
                if (ks.next()) p.setId(ks.getInt(1));
            }
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error guardar producto: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(ProductoDTO p) {
        String sql = "UPDATE productos SET nombre=?, valor_unitario=? WHERE id=?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getValorUnitario());
            ps.setInt   (3, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error actualizar producto: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "UPDATE productos SET activo=0 WHERE id=?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public List<ProductoDTO> listarTodos() {
        List<ProductoDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos WHERE activo=1 ORDER BY nombre";
        try (Statement st = conn().createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) { System.err.println("Error listar productos: " + e.getMessage()); }
        return lista;
    }

    public ProductoDTO buscarPorId(int id) {
        String sql = "SELECT * FROM productos WHERE id=? AND activo=1";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapear(rs);
        } catch (SQLException e) { System.err.println("Error buscar producto: " + e.getMessage()); }
        return null;
    }

    private ProductoDTO mapear(ResultSet rs) throws SQLException {
        ProductoDTO p = new ProductoDTO();
        p.setId            (rs.getInt   ("id"));
        p.setNombre        (rs.getString("nombre"));
        p.setValorUnitario (rs.getDouble("valor_unitario"));
        p.setActivo        (rs.getBoolean("activo"));
        return p;
    }
}