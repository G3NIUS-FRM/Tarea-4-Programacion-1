import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class UsuarioDAO {
  
  private Connection conn = Conexion.getInstancia().getConnection();

  public boolean registrar(String nombre, String apellido, String username, String email, String phone,
      String password) {
    String query = "INSERT INTO usuario (nombre, apellido, username, email, phone_number, password) VALUES(?, ?, ?, ?, ?, ?)";
    try {
      PreparedStatement ps = conn.prepareStatement(query);
      ps.setString(1, nombre);
      ps.setString(2, apellido);
      ps.setString(3, username);
      ps.setString(4, email);
      ps.setString(5, phone);
      ps.setString(6, password);

      int filasAfectadas = ps.executeUpdate();
      return filasAfectadas > 0;

    } catch (SQLException e) {
      System.err.println("Hubo un error: " + e.getMessage());
      return false;
    }
  }

  public boolean login(String username, String password) {
    String query = "SELECT username, password FROM usuario WHERE username = ? AND password = ?";
    try {
      PreparedStatement ps = conn.prepareStatement(query);
      ps.setString(1, username);
      ps.setString(2, password);

      try (ResultSet rs = ps.executeQuery()) {
        return rs.next();
      }

    } catch (SQLException e) {
      System.err.println("Hubo un error: " + e.getMessage());
      return false;
    }
  }

  public boolean eliminarUsuario(int id) {
    String query = "DELETE FROM usuario WHERE id = ?";

    try{
      PreparedStatement ps = conn.prepareStatement(query);
      ps.setInt(1, id);

      int filasAfectadas = ps.executeUpdate();

      return filasAfectadas>0;
    } catch (SQLException e) {
      System.err.println("Hubo un error: " + e.getMessage());
      return false;
    }
  };
  public boolean actualizar(int id, String nombre, String apellido, String username, String email, String phone) {
    String query = "UPDATE usuario SET nombre = ?, apellido = ?, username = ?, email = ?, phone_number = ? WHERE id = ?";

    try (PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setString(1, nombre);
        ps.setString(2, apellido);
        ps.setString(3, username);
        ps.setString(4, email);
        ps.setString(5, phone);
        ps.setInt(6, id);

        int filasAfectadas = ps.executeUpdate();
        return filasAfectadas > 0;

    } catch (SQLException e) {
        System.err.println("Hubo un error al actualizar: " + e.getMessage());
        return false;
    }
  }

  public List<Usuario> getUsuarios() {
    List<Usuario> listaUsuarios = new ArrayList<>();
    String query = "SELECT id, nombre, apellido, username, email, phone_number FROM usuario";
    try {
      PreparedStatement ps = conn.prepareStatement(query);
      try (ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
          Usuario u = new Usuario(
              rs.getInt("id"),
              rs.getString("nombre"),
              rs.getString("apellido"),
              rs.getString("username"),
              rs.getString("email"),
              rs.getString("phone_number"));
          listaUsuarios.add(u);
        }
      }
    } catch (SQLException e) {
      System.err.println("Hubo un error: " + e.getMessage());
    }
    return listaUsuarios;
  }
}