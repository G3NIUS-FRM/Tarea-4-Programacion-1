import java.util.List;
/*
Utilizamos la interfaz debido a que esta nos permite implementar multiples
codigos para las mismas funciones

Entonces a la hora de agregar nuevos servicios, se facilita mucho el trabajo
*/
public interface UsuarioDAO {

    boolean registrar(String nombre, String apellido, String username, String email, String phone, String password);

    boolean login(String username, String password);

    boolean eliminarUsuario(int id);

    boolean actualizar(int id, String nombre, String apellido, String username, String email, String phone);

    List<Usuario> getUsuarios();
}
