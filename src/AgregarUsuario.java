import javax.swing.*;
import java.awt.*;

public class AgregarUsuario extends JFrame {

  private UsuarioDAO dao = new UsuarioDAO();
  private VentanaPrincipal ventanaPrincipal;

  public AgregarUsuario(VentanaPrincipal ventanaPrincipal) {
    this.ventanaPrincipal = ventanaPrincipal;
    setSize(800, 680);
    setTitle("Agregar Usuario");
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setLayout(new GridBagLayout());
    getContentPane().setBackground(Tema.FONDO);
    setIconImage(Tema.icono().getImage());

    JPanel panelVertical = new JPanel();
    panelVertical.setLayout(new BoxLayout(panelVertical, BoxLayout.Y_AXIS));
    panelVertical.setBackground(Tema.FONDO);
    panelVertical.setBorder(BorderFactory.createEmptyBorder(28, 40, 28, 40));

    JLabel titulo = Componentes.crearTitulo("Agregar Usuario");
    panelVertical.add(titulo);
    panelVertical.add(Box.createRigidArea(new Dimension(0, 6)));
    panelVertical.add(Componentes.crearSeparador());
    panelVertical.add(Box.createRigidArea(new Dimension(0, 10)));
    panelVertical.add(Componentes.crearSubtitulo("Completa los datos del nuevo usuario"));
    panelVertical.add(Box.createRigidArea(new Dimension(0, 22)));

    // Campos del formulario (se crean y se añaden al panel automáticamente)
    JTextField txtNombre = Componentes.crearCampoTexto(panelVertical, "Nombre:", false);
    JTextField txtApellido = Componentes.crearCampoTexto(panelVertical, "Apellido:", false);
    JTextField txtUsuario = Componentes.crearCampoTexto(panelVertical, "Username:", false);
    JTextField txtEmail = Componentes.crearCampoTexto(panelVertical, "Email:", false);
    JTextField txtPhone = Componentes.crearCampoTexto(panelVertical, "Número Telefónico:", false);

    // Hacemos cast a (JPasswordField) para conservar el método getPassword()
    JPasswordField txtPassword = (JPasswordField) Componentes.crearCampoTexto(panelVertical, "Contraseña:", true);
    JPasswordField txtConfirmPassword = (JPasswordField) Componentes.crearCampoTexto(panelVertical,
        "Confirma la contraseña:", true);

    panelVertical.add(Box.createRigidArea(new Dimension(0, 10)));

    JButton btnAgregar = new JButton("Agregar usuario");
    Componentes.botonPrimario(btnAgregar);
    panelVertical.add(btnAgregar);

    btnAgregar.addActionListener(e -> {
      String nombre = txtNombre.getText().trim();
      String apellido = txtApellido.getText().trim();
      String username = txtUsuario.getText().trim();
      String email = txtEmail.getText().trim();
      String phone = txtPhone.getText().trim();
      String password = new String(txtPassword.getPassword());
      String confirmPassword = new String(txtConfirmPassword.getPassword());

      String[] nombresCampos = {"Nombre", "Apellido", "Nombre de usuario", "Correo electrónico",
          "Número telefónico", "Contraseña", "Confirmar contraseña"};
      String[] valoresCampos = {nombre, apellido, username, email, phone, password, confirmPassword};
      for (int i = 0; i < valoresCampos.length; i++) {
        if (valoresCampos[i].trim().isEmpty()) {
          JOptionPane.showMessageDialog(this, "Falta completar el campo: " + nombresCampos[i] + ".",
              "Campo obligatorio", JOptionPane.WARNING_MESSAGE);
          return;
        }
      }

      if (!password.equals(confirmPassword)) {
        JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.", "Error de contraseña",
            JOptionPane.WARNING_MESSAGE);
        return;
      }
      
      boolean agregado = dao.registrar(nombre, apellido, username, email, phone, password);

      if (agregado) {
        JOptionPane.showMessageDialog(this, "Se ha agregado al usuario exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        ventanaPrincipal.cargarDatosTabla();
        dispose();
      }else {
        JOptionPane.showMessageDialog(this, "No se pudo agregar el usuario. Verifica si el username o email ya existen.", "Error", JOptionPane.ERROR_MESSAGE);
      }
    });
    add(panelVertical);
    Componentes.ajustarAlto(this, panelVertical, 680);
  }
  
}
