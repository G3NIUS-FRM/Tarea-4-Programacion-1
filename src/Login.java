import java.awt.Dimension;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login extends VentanaBase {

    public Login() {
        super("Login", 800, 600, JFrame.EXIT_ON_CLOSE);
    }

    @Override
    protected void construir() {
        JPanel panel = panelVertical();

        JLabel titulo = Componentes.crearTitulo("Login");
        panel.add(titulo);
        panel.add(Box.createRigidArea(new Dimension(0, 6)));
        panel.add(Componentes.crearSeparador());
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(Componentes.crearSubtitulo("Accede a tu cuenta para continuar"));
        panel.add(Box.createRigidArea(new Dimension(0, 28)));

        JTextField txtUsuario = Componentes.crearCampoTexto(panel, "Usuario:", false);
        JPasswordField txtPassword = (JPasswordField) Componentes.crearCampoTexto(panel, "Contraseña:", true);

        panel.add(Box.createRigidArea(new Dimension(0, 12)));

        JButton btnLogin = new JButton("Iniciar Sesión");
        Componentes.botonPrimario(btnLogin);

        JButton btnRegistro = new JButton("Regístrate");
        Componentes.botonSecundario(btnRegistro);

        btnLogin.addActionListener(e -> {
            String username = txtUsuario.getText().trim();
            String password = new String(txtPassword.getPassword());

            if (Validaciones.vacio(username) || Validaciones.vacio(password)) {
                JOptionPane.showMessageDialog(this, "Por favor, ingresa tu usuario y contraseña.", "Campos vacíos",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (dao.login(username, password)) {
                FabricaVentanas.crear(FabricaVentanas.Tipo.PRINCIPAL).abrir();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.", "Error de acceso",
                    JOptionPane.ERROR_MESSAGE);
                txtPassword.setText("");
            }
        });

        btnRegistro.addActionListener(e -> {
            FabricaVentanas.crear(FabricaVentanas.Tipo.REGISTRO).abrir();
            dispose();
        });

        panel.add(btnLogin);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(btnRegistro);

        montarFormulario(panel);
        Componentes.ajustarAlto(this, panel, 600);
    }
}
