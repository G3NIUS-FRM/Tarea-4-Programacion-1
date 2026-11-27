import javax.swing.*;
import java.awt.*;

public class Registro extends JFrame {

  private UsuarioDAO dao = new UsuarioDAO();

  public Registro() {
    setTitle("Registro");
    setSize(800, 680);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new GridBagLayout());
    getContentPane().setBackground(Tema.FONDO);
    setIconImage(Tema.icono().getImage());

    JPanel panelVertical = new JPanel();
    panelVertical.setLayout(new BoxLayout(panelVertical, BoxLayout.Y_AXIS));
    panelVertical.setBackground(Tema.FONDO);
    panelVertical.setBorder(BorderFactory.createEmptyBorder(28, 40, 28, 40));

    // Título
    JLabel titulo = Componentes.crearTitulo("Registro");
    panelVertical.add(titulo);
    panelVertical.add(Box.createRigidArea(new Dimension(0, 6)));
    panelVertical.add(Componentes.crearSeparador());
    panelVertical.add(Box.createRigidArea(new Dimension(0, 10)));
    panelVertical.add(Componentes.crearSubtitulo("Crea una cuenta para acceder al sistema"));
    panelVertical.add(Box.createRigidArea(new Dimension(0, 22)));

    // Campos del formulario (se crean y se añaden al panel automáticamente)
    JTextField txtNombre = Componentes.crearCampoTexto(panelVertical, "Nombre:", false);
    JTextField txtApellido = Componentes.crearCampoTexto(panelVertical, "Apellido:", false);
    JTextField txtUsuario = Componentes.crearCampoTexto(panelVertical, "Username:", false);
    JTextField txtEmail = Componentes.crearCampoTexto(panelVertical, "Email:", false);
    JTextField txtPhone = Componentes.crearCampoTexto(panelVertical, "Número Telefónico:", false);

    // Hacemos cast a (JPasswordField) para conservar el método getPassword()
    JPasswordField txtPassword = (JPasswordField) Componentes.crearCampoTexto(panelVertical, "Contraseña:", true);
    JPasswordField txtConfirmPassword = (JPasswordField) Componentes.crearCampoTexto(panelVertical, "Confirma la contraseña:", true);

    panelVertical.add(Box.createRigidArea(new Dimension(0, 10)));

    // Botones
    JButton btnRegistrar = new JButton("Regístrate");
    Componentes.botonPrimario(btnRegistrar);

    JButton btnVolverLogin = new JButton("¿Ya tienes cuenta? Inicia sesión");
    Componentes.botonEnlace(btnVolverLogin);

    // Acción de registrar en Base de Datos
    btnRegistrar.addActionListener(e -> {
      String nombre = txtNombre.getText().trim();
      String apellido = txtApellido.getText().trim();
      String username = txtUsuario.getText().trim();
      String email = txtEmail.getText().trim();
      String phone = txtPhone.getText().trim();
      String password = new String(txtPassword.getPassword());
      String confirmPassword = new String(txtConfirmPassword.getPassword());

      // 1. Indicar el primer campo obligatorio que falta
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

      // 2. Validar coincidencia de contraseñas
      if (!password.equals(confirmPassword)) {
        JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.", "Error de contraseña", JOptionPane.ERROR_MESSAGE);
        return;
      }

      // 3. Guardar en BD y verificar resultado
      boolean registrado = dao.registrar(nombre, apellido, username, email, phone, password);

      if (registrado) {
        JOptionPane.showMessageDialog(this, "¡Registro exitoso! Ahora puedes iniciar sesión.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        new Login().setVisible(true);
        dispose();
      } else {
        JOptionPane.showMessageDialog(this, "No se pudo registrar el usuario. Verifica si el username o email ya existen.", "Error de registro", JOptionPane.ERROR_MESSAGE);
      }
    });

    // Acción para regresar al Login
    btnVolverLogin.addActionListener(e -> {
      new Login().setVisible(true);
      dispose();
    });

    // Añadir botones al panel
    panelVertical.add(btnRegistrar);
    panelVertical.add(Box.createRigidArea(new Dimension(0, 10)));
    panelVertical.add(btnVolverLogin);

    // Añadir el panel completo al JFrame
    add(panelVertical);
    Componentes.ajustarAlto(this, panelVertical, 680);
  }
}