import java.util.Objects;

public class Usuario {

    private final int id;
    private final String nombre;
    private final String apellido;
    private final String username;
    private final String email;
    private final String phoneNumber;

    public Usuario(int id, String nombre, String apellido, String username, String email, String phoneNumber) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.username = username;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Usuario)) {
            return false;
        }
        Usuario otro = (Usuario) objeto;
        return id == otro.id && Objects.equals(username, otro.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, username);
    }

    @Override
    public String toString() {
        return "Usuario{id=" + id
            + ", nombre='" + nombre + '\''
            + ", apellido='" + apellido + '\''
            + ", username='" + username + '\''
            + ", email='" + email + '\''
            + ", phoneNumber='" + phoneNumber + '\'' + '}';
    }
}
