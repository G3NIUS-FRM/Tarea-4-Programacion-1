import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Para la base de datos, estare utilizando Singleton porque evito que se cree conexion para cada interaccion con la base de datos
public class Conexion {

    //Instancia seria como el codigo interactua con la clase
    private static Conexion instancia;
    private final Connection conn;

    private static final String URL = "jdbc:mysql://localhost:3306/tarea4_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Para Singleton, necesitamos que el contructor este privado para que no se creen mas de una conexion
    private Conexion() {
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new IllegalStateException("No se pudo conectar a la base de datos: " + e.getMessage(), e);
        }
    }

    public static Conexion getInstancia() {
      // Validamos que no exista ninguna conexion, para crearla
        try {
            if (instancia == null || instancia.conn == null || instancia.conn.isClosed()) {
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
