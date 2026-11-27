import java.sql.*;


// Para la base de datos, estare utilizando Singleton porque evito que se cree conexion para cada interaccion con la base de datos
public class Conexion {

  //Instancia seria como el codigo interactua con la clase
  private static Conexion instancia;
  private Connection conn;

  private static final String URL = "jdbc:mysql://localhost:3306/tarea4_db";
  private static final String USER = "root";
  private static final String PASSWORD = "";

  // Para Singleton, necesitamos que el contructor este privado para que no se creen mas de una conexion
  private Conexion() {
    try {
      conn = DriverManager.getConnection(URL, USER, PASSWORD);
      System.out.println("Conexion Existosa");
    } catch (SQLException e) {
      System.err.println("Error al conectar a la base de datos: " + e.getMessage());
    }
  }
  
  
  public static Conexion getInstancia() {
    // Validamos que no exista ninguna conexion, para crearla
    try {
      if (instancia == null || instancia.getConnection() == null || instancia.getConnection().isClosed()) {
        instancia = new Conexion();
      }
    } catch (SQLException e) {
      e.printStackTrace();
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
                System.out.println("Conexión cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}

               