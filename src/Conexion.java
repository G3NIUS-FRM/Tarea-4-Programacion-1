import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static Conexion instancia;
    private final Connection conn;

    private static final String URL = "jdbc:mysql://localhost:3306/tarea4_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private Conexion() {
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new IllegalStateException("No se pudo conectar a la base de datos: " + e.getMessage(), e);
        }
    }

    public static Conexion getInstancia() {
        try {
            if (instancia == null || instancia.conn.isClosed()) {
                instancia = new Conexion();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("No se pudo verificar el estado de la conexión: " + e.getMessage(), e);
        }
        return instancia;
    }

    public Connection getConnection() {
        return conn;
    }

    public void cerrarConexion() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }

    public static void cerrar() {
        if (instancia != null) {
            instancia.cerrarConexion();
        }
    }
}
