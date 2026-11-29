package emanuel.flores.lizarbe.proyect.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Clase DAO (Data Access Object): única encargada de hablar con la base de datos MySQL
public class CasoDAO {

    // 1. LISTAR: trae solo los registros activos (estado = 'A') para llenar el TableView
    public List<Caso> listar() {
        List<Caso> lista = new ArrayList<>();
        String sql = "SELECT * FROM caso WHERE estado = 'A'"; // <-- Cambia 'caso' por tu tabla

        // try-with-resources: cierra automáticamente la conexión y consultas al terminar
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Recorre fila por fila los resultados de MySQL y los convierte en objetos Java
            while (rs.next()) {
                Caso c = new Caso();
                c.setId(rs.getInt("id"));                     // El texto entre comillas es el nombre
                c.setProducto(rs.getString("producto"));       // exacto de la columna en MySQL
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

    // 2. INSERTAR: guarda un registro nuevo y le asigna estado 'A' (Activo) por defecto
    public void insertar(Caso c) {
        // Cada signo '?' representa un dato que se llenará abajo en ese mismo orden
        String sql = "INSERT INTO caso (producto, precio, categoria, proveedor, estado) VALUES (?, ?, ?, ?, 'A')";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, c.getProducto());   // 1er '?' -> producto
            ps.setDouble(2, c.getPrecio());     // 2do '?' -> precio
            ps.setString(3, c.getCategoria());  // 3er '?' -> categoria
            ps.setString(4, c.getProveedor());  // 4to '?' -> proveedor
            ps.executeUpdate();                 // Ejecuta el INSERT en MySQL
        } catch (SQLException e) {
            System.err.println("Error al insertar: " + e.getMessage());
        }
    }

    // 3. MODIFICAR: actualiza los datos de una fila existente usando su 'id'
    public void actualizar(Caso c) {
        String sql = "UPDATE caso SET producto = ?, precio = ?, categoria = ?, proveedor = ? WHERE id = ?";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, c.getProducto());
            ps.setDouble(2, c.getPrecio());
            ps.setString(3, c.getCategoria());
            ps.setString(4, c.getProveedor());
            ps.setInt(5, c.getId());            // 5to '?' -> el WHERE id = ? (clave para no actualizar toda la tabla)
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
        }
    }

    // 4. ELIMINADO LÓGICO: no borra la fila con DELETE, solo cambia su estado a 'I' (Inactivo)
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