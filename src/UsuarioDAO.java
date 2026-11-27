import java.util.List;

public interface UsuarioDAO {

    boolean registrar(String nombre, String apellido, String username, String email, String phone, String password);

    boolean login(String username, String password);

    boolean eliminarUsuario(int id);

    boolean actualizar(int id, String nombre, String apellido, String username, String email, String phone);

    List<Usuario> getUsuarios();
}
