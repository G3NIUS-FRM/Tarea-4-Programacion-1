import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private UsuarioDAO dao = new UsuarioDAO();
    // Ventana del login
    public Login() {
        setTitle("Login");
        setSize(800, 600);
        setLocationRelativeTo(null); // Centra la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        getContentPane().setBackground(Tema.FONDO);
        setIconImage(Tema.icono().getImage());

        JPanel panelVertical = new JPanel();
        panelVertical.setLayout(new BoxLayout(panelVertical, BoxLayout.Y_AXIS));
        panelVertical.setBackground(Tema.FONDO);
        panelVertical.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Título
        JLabel titulo = Componentes.crearTitulo("Login");
        panelVertical.add(titulo);
        panelVertical.add(Box.createRigidArea(new Dimension(0, 6)));
        panelVertical.add(Componentes.crearSeparador());
        panelVertical.add(Box.createRigidArea(new Dimension(0, 10)));
        panelVertical.add(Componentes.crearSubtitulo("Accede a tu cuenta para continuar"));
        panelVertical.add(Box.createRigidArea(new Dimension(0, 28)));

        // Campos del formulario usando tu clase Componentes
        JTextField txtUsuario = Componentes.crearCampoTexto(panelVertical, "Usuario:", false);
        JPasswordField txtPassword = (JPasswordField) Componentes.crearCampoTexto(panelVertical, "Contraseña:", true);

        panelVertical.add(Box.createRigidArea(new Dimension(0, 12)));

        // Botones
        JButton btnLogin = new JButton("Iniciar Sesión");
        Componentes.botonPrimario(btnLogin);

        JButton btnRegistro = new JButton("Regístrate");
        Componentes.botonSecundario(btnRegistro);

        // Acción de iniciar sesión
        btnLogin.addActionListener(e -> {
            String username = txtUsuario.getText().trim();
            String password = new String(txtPassword.getPassword());

            // 1. Validar que no estén vacíos
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, ingresa tu usuario y contraseña.", "Campos vacíos", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 2. Validar credenciales en la base de datos
            boolean accesoPermitido = dao.login(username, password);

            if (accesoPermitido) {
                VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
                ventanaPrincipal.setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.", "Error de acceso", JOptionPane.ERROR_MESSAGE);
                txtPassword.setText(""); // Limpia el campo de contraseña por seguridad
            }
        });

        // Acción para ir al Registro
        btnRegistro.addActionListener(e -> {
            Registro registroVentana = new Registro();
            registroVentana.setVisible(true);
            dispose();
        });

        // Añadir botones al panel
        panelVertical.add(btnLogin);
        panelVertical.add(Box.createRigidArea(new Dimension(0, 10)));
        panelVertical.add(btnRegistro);

        add(panelVertical);
        Componentes.ajustarAlto(this, panelVertical, 600);
    }
}