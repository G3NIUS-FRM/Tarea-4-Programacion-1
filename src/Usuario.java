public class Usuario {
    private int id;
    private String nombre;
    private String apellido;
    private String username;
    private String email;
    private String phoneNumber;

    public Usuario(int id, String nombre, String apellido, String username, String email, String phoneNumber) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.username = username;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
}