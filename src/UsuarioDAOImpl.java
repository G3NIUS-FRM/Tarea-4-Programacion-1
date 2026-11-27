import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAOImpl implements UsuarioDAO {

    private Connection conexion() {
        return Conexion.getInstancia().getConnection();
    }

    @Override
    public boolean registrar(String nombre, String apellido, String username, String email, String phone,
        String password) {
        String query = "INSERT INTO usuario (nombre, apellido, username, email, phone_number, password) VALUES(?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conexion().prepareStatement(query)) {
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, username);
            ps.setString(4, email);
            ps.setString(5, phone);
            ps.setString(6, Hash.sha256(password));

            return ps.executeUpdate() > 0;
        } catch (SQLException | RuntimeException e) {
            System.err.println("Error al registrar usuario: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean login(String username, String password) {
        String query = "SELECT id FROM usuario WHERE username = ? AND password = ?";
        try (PreparedStatement ps = conexion().prepareStatement(query)) {
            ps.setString(1, username);
            ps.setString(2, Hash.sha256(password));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException | RuntimeException e) {
            System.err.println("Error al iniciar sesión: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminarUsuario(int id) {
        String query = "DELETE FROM usuario WHERE id = ?";
        try (PreparedStatement ps = conexion().prepareStatement(query)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException | RuntimeException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(int id, String nombre, String apellido, String username, String email, String phone) {
        String query = "UPDATE usuario SET nombre = ?, apellido = ?, username = ?, email = ?, phone_number = ? WHERE id = ?";
        try (PreparedStatement ps = conexion().prepareStatement(query)) {
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, username);
            ps.setString(4, email);
            ps.setString(5, phone);
            ps.setInt(6, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException | RuntimeException e) {
            System.err.println("Error al actualizar usuario: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Usuario> getUsuarios() {
        List<Usuario> listaUsuarios = new ArrayList<>();
        String query = "SELECT id, nombre, apellido, username, email, phone_number FROM usuario";
        try (PreparedStatement ps = conexion().prepareStatement(query)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    listaUsuarios.add(new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("username"),
                        rs.getString("email"),
                        rs.getString("phone_number")));
                }
            }
            return listaUsuarios;
        } catch (SQLException | RuntimeException e) {
            System.err.println("Error al consultar usuarios: " + e.getMessage());
            return listaUsuarios;
        }
    }
}
