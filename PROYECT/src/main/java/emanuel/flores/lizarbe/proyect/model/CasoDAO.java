package emanuel.flores.lizarbe.proyect.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CasoDAO {

    // 1. LISTAR (solo los activos)
    public List<Caso> listar() {
        List<Caso> lista = new ArrayList<>();
        String sql = "SELECT * FROM caso WHERE estado = 'A'";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Caso c = new Caso();
                c.setId(rs.getInt("id"));
                c.setProducto(rs.getString("producto"));
                c.setPrecio(rs.getDouble("precio"));
                c.setCategoria(rs.getString("categoria"));
                c.setProveedor(rs.getString("proveedor"));
                c.setEstado(rs.getString("estado"));
                lista.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    // 2. INSERTAR (corregido con 4 '?' para producto, precio, categoria y proveedor)
    public void insertar(Caso c) {
        String sql = "INSERT INTO caso (producto, precio, categoria, proveedor, estado) VALUES (?, ?, ?, ?, 'A')";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, c.getProducto());
            ps.setDouble(2, c.getPrecio());
            ps.setString(3, c.getCategoria());
            ps.setString(4, c.getProveedor());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al insertar: " + e.getMessage());
        }
    }

    // 3. MODIFICAR (corregido incluyendo precio = ?)
    public void actualizar(Caso c) {
        String sql = "UPDATE caso SET producto = ?, precio = ?, categoria = ?, proveedor = ? WHERE id = ?";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, c.getProducto());
            ps.setDouble(2, c.getPrecio());
            ps.setString(3, c.getCategoria());
            ps.setString(4, c.getProveedor());
            ps.setInt(5, c.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
        }
    }

    // 4. ELIMINADO LÓGICO (cambia estado a 'I' en vez de borrar la fila)
    public void eliminarLogico(int id) {
        String sql = "UPDATE caso SET estado = 'I' WHERE id = ?";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }
}