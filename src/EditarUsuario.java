import java.awt.Dimension;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class EditarUsuario extends VentanaBase {

    private final VentanaPrincipal ventanaPrincipal;
    private final Usuario usuario;

    public EditarUsuario(VentanaPrincipal ventanaPrincipal, Usuario usuario) {
        super("Editar Usuario", 800, 620, JFrame.DISPOSE_ON_CLOSE);
        this.ventanaPrincipal = ventanaPrincipal;
        this.usuario = usuario;
    }

    @Override
    protected void construir() {
        JPanel panel = panelVertical();

        JLabel titulo = Componentes.crearTitulo("Editar Usuario");
        panel.add(titulo);
        panel.add(Box.createRigidArea(new Dimension(0, 6)));
        panel.add(Componentes.crearSeparador());
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(Componentes.crearSubtitulo("Actualiza los datos del usuario seleccionado"));
        panel.add(Box.createRigidArea(new Dimension(0, 22)));

        JTextField txtNombre = Componentes.crearCampoTexto(panel, "Nombre:", false);
        JTextField txtApellido = Componentes.crearCampoTexto(panel, "Apellido:", false);
        JTextField txtUsuario = Componentes.crearCampoTexto(panel, "Username:", false);
        JTextField txtEmail = Componentes.crearCampoTexto(panel, "Email:", false);
        JTextField txtPhone = Componentes.crearCampoTexto(panel, "Número Telefónico:", false);

        txtNombre.setText(usuario.getNombre());
        txtApellido.setText(usuario.getApellido());
        txtUsuario.setText(usuario.getUsername());
        txtEmail.setText(usuario.getEmail());
        txtPhone.setText(usuario.getPhoneNumber());

        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        JButton btnGuardar = new JButton("Guardar Cambios");
        Componentes.botonPrimario(btnGuardar);
        panel.add(btnGuardar);

        btnGuardar.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellido.getText().trim();
            String username = txtUsuario.getText().trim();
            String email = txtEmail.getText().trim();
            String phone = txtPhone.getText().trim();

            if (Validaciones.vacio(nombre) || Validaciones.vacio(apellido) || Validaciones.vacio(username)
                || Validaciones.vacio(email) || Validaciones.vacio(phone)) {
                JOptionPane.showMessageDialog(this, "Por favor, completa todos los campos.", "Campos vacíos",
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

            if (dao.actualizar(usuario.getId(), nombre, apellido, username, email, phone)) {
                JOptionPane.showMessageDialog(this, "Usuario actualizado exitosamente.", "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
                ventanaPrincipal.cargarDatosTabla();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                    "No se pudo actualizar. Verifica que el username y el correo no estén registrados "
                        + "o que la base de datos esté disponible.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        montarFormulario(panel);
        Componentes.ajustarAlto(this, panel, 620);
    }
}
