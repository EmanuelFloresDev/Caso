package emanuel.flores.lizarbe.proyect.model;

import io.github.cdimascio.dotenv.Dotenv;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final Dotenv dotenv = Dotenv.load();

    private static final String HOST = dotenv.get("DB_HOST");
    private static final String PORT = dotenv.get("DB_PORT");
    private static final String NAME = dotenv.get("DB_NAME");
    private static final String USER = dotenv.get("DB_USER");
    private static final String PASS = dotenv.get("DB_PASS");

    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + NAME
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Lima";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void main(String[] args) {
        try (Connection cn = getConnection()) {
            if (cn != null && !cn.isClosed()) {
                System.out.println("¡Conexión exitosa a la BD: " + NAME + "!");
            }
        } catch (SQLException e) {
            System.err.println("Error al conectar: " + e.getMessage());
        }
    }
}