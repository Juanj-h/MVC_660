package modelo.dao;

import modelo.conexion.Conexion;
import modelo.dto.ClienteDTO;
import modelo.dto.CompraDTO;
import modelo.dto.ProductoDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {

    private Connection conn() { return Conexion.getInstancia().getConnection(); }

    public boolean guardar(CompraDTO c) {
        String sql = "INSERT INTO compras (id_cliente, id_producto, cantidad, precio_total, descuento_pct, precio_real) VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt   (1, c.getCliente().getId());
            ps.setInt   (2, c.getProducto().getId());
            ps.setInt   (3, c.getCantidad());
            ps.setDouble(4, c.getPrecioTotal());
            ps.setDouble(5, c.getDescuentoPct());
            ps.setDouble(6, c.getPrecioReal());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                ResultSet ks = ps.getGeneratedKeys();
                if (ks.next()) c.setId(ks.getInt(1));
            }
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error guardar compra: " + e.getMessage());
            return false;
        }
    }

    public List<CompraDTO> listarTodas() {
        List<CompraDTO> lista = new ArrayList<>();
        String sql = "SELECT co.*, cl.nombre, cl.apellido, cl.tipo, " +
                     "pr.nombre as prod_nombre, pr.valor_unitario " +
                     "FROM compras co " +
                     "JOIN clientes cl ON co.id_cliente = cl.id " +
                     "JOIN productos pr ON co.id_producto = pr.id " +
                     "ORDER BY co.fecha DESC";
        try (Statement st = conn().createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) { System.err.println("Error listar compras: " + e.getMessage()); }
        return lista;
    }

    public List<CompraDTO> listarPorCliente(int idCliente) {
        List<CompraDTO> lista = new ArrayList<>();
        String sql = "SELECT co.*, cl.nombre, cl.apellido, cl.tipo, " +
                     "pr.nombre as prod_nombre, pr.valor_unitario " +
                     "FROM compras co " +
                     "JOIN clientes cl ON co.id_cliente = cl.id " +
                     "JOIN productos pr ON co.id_producto = pr.id " +
                     "WHERE co.id_cliente=? ORDER BY co.fecha DESC";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) { System.err.println("Error listar compras cliente: " + e.getMessage()); }
        return lista;
    }

    private CompraDTO mapear(ResultSet rs) throws SQLException {
        CompraDTO c = new CompraDTO();
        c.setId(rs.getInt("id"));
        c.setCantidad   (rs.getInt   ("cantidad"));
        c.setPrecioTotal(rs.getDouble("precio_total"));
        c.setDescuentoPct(rs.getDouble("descuento_pct"));
        c.setPrecioReal (rs.getDouble("precio_real"));
        c.setFecha      (rs.getTimestamp("fecha"));

        ClienteDTO cl = new ClienteDTO();
        cl.setId      (rs.getInt   ("id_cliente"));
        cl.setNombre  (rs.getString("nombre"));
        cl.setApellido(rs.getString("apellido"));
        cl.setTipo    (rs.getString("tipo"));
        c.setCliente(cl);

        ProductoDTO p = new ProductoDTO();
        p.setId           (rs.getInt   ("id_producto"));
        p.setNombre       (rs.getString("prod_nombre"));
        p.setValorUnitario(rs.getDouble("valor_unitario"));
        c.setProducto(p);

        return c;
    }
}