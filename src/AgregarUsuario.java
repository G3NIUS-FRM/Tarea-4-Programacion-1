import java.awt.Dimension;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class AgregarUsuario extends VentanaBase {

    private final VentanaPrincipal ventanaPrincipal;

    public AgregarUsuario(VentanaPrincipal ventanaPrincipal) {
        super("Agregar Usuario", 800, 680, JFrame.DISPOSE_ON_CLOSE);
        this.ventanaPrincipal = ventanaPrincipal;
    }

    @Override
    protected void construir() {
        JPanel panel = panelVertical();

        JLabel titulo = Componentes.crearTitulo("Agregar Usuario");
        panel.add(titulo);
        panel.add(Box.createRigidArea(new Dimension(0, 6)));
        panel.add(Componentes.crearSeparador());
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(Componentes.crearSubtitulo("Completa los datos del nuevo usuario"));
        panel.add(Box.createRigidArea(new Dimension(0, 22)));

        JTextField txtNombre = Componentes.crearCampoTexto(panel, "Nombre:", false);
        JTextField txtApellido = Componentes.crearCampoTexto(panel, "Apellido:", false);
        JTextField txtUsuario = Componentes.crearCampoTexto(panel, "Username:", false);
        JTextField txtEmail = Componentes.crearCampoTexto(panel, "Email:", false);
        JTextField txtPhone = Componentes.crearCampoTexto(panel, "Número Telefónico:", false);
        JPasswordField txtPassword = (JPasswordField) Componentes.crearCampoTexto(panel, "Contraseña:", true);
        JPasswordField txtConfirmPassword =
            (JPasswordField) Componentes.crearCampoTexto(panel, "Confirma la contraseña:", true);

        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        JButton btnAgregar = new JButton("Agregar usuario");
        Componentes.botonPrimario(btnAgregar);
        panel.add(btnAgregar);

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
                if (Validaciones.vacio(valoresCampos[i])) {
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

            if (!Validaciones.emailValido(email)) {
                JOptionPane.showMessageDialog(this, "El correo electrónico no tiene un formato válido.",
                    "Correo inválido", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!Validaciones.telefonoValido(phone)) {
                JOptionPane.showMessageDialog(this, "El número telefónico debe tener entre 7 y 15 dígitos.",
                    "Teléfono inválido", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (dao.registrar(nombre, apellido, username, email, phone, password)) {
                JOptionPane.showMessageDialog(this, "Se ha agregado al usuario exitosamente", "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
                ventanaPrincipal.cargarDatosTabla();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                    "No se pudo agregar el usuario. Verifica que el username y el correo no estén registrados "
                        + "o que la base de datos esté disponible.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        montarFormulario(panel);
        Componentes.ajustarAlto(this, panel, 680);
    }
}
