import javax.swing.*;
import java.awt.*;

public class EditarUsuario extends JFrame {

    private UsuarioDAO dao = new UsuarioDAO();
    private VentanaPrincipal ventanaPrincipal;
    private Usuario usuario;

    public EditarUsuario(VentanaPrincipal ventanaPrincipal, Usuario usuario) {
        this.ventanaPrincipal = ventanaPrincipal;
        this.usuario = usuario;

        setSize(800, 620);
        setTitle("Editar Usuario");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());
        getContentPane().setBackground(Tema.FONDO);
        setIconImage(Tema.icono().getImage());

        JPanel panelVertical = new JPanel();
        panelVertical.setLayout(new BoxLayout(panelVertical, BoxLayout.Y_AXIS));
        panelVertical.setBackground(Tema.FONDO);
        panelVertical.setBorder(BorderFactory.createEmptyBorder(28, 40, 28, 40));

        JLabel titulo = Componentes.crearTitulo("Editar Usuario");
        panelVertical.add(titulo);
        panelVertical.add(Box.createRigidArea(new Dimension(0, 6)));
        panelVertical.add(Componentes.crearSeparador());
        panelVertical.add(Box.createRigidArea(new Dimension(0, 10)));
        panelVertical.add(Componentes.crearSubtitulo("Actualiza los datos del usuario seleccionado"));
        panelVertical.add(Box.createRigidArea(new Dimension(0, 22)));

        // Campos del formulario
        JTextField txtNombre = Componentes.crearCampoTexto(panelVertical, "Nombre:", false);
        JTextField txtApellido = Componentes.crearCampoTexto(panelVertical, "Apellido:", false);
        JTextField txtUsuario = Componentes.crearCampoTexto(panelVertical, "Username:", false);
        JTextField txtEmail = Componentes.crearCampoTexto(panelVertical, "Email:", false);
        JTextField txtPhone = Componentes.crearCampoTexto(panelVertical, "Número Telefónico:", false);

        // Precargar los datos actuales del usuario seleccionado
        txtNombre.setText(usuario.getNombre());
        txtApellido.setText(usuario.getApellido());
        txtUsuario.setText(usuario.getUsername());
        txtEmail.setText(usuario.getEmail());
        txtPhone.setText(usuario.getPhoneNumber());

        panelVertical.add(Box.createRigidArea(new Dimension(0, 10)));

        JButton btnGuardar = new JButton("Guardar Cambios");
        Componentes.botonPrimario(btnGuardar);
        panelVertical.add(btnGuardar);

        btnGuardar.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellido.getText().trim();
            String username = txtUsuario.getText().trim();
            String email = txtEmail.getText().trim();
            String phone = txtPhone.getText().trim();

            if (nombre.isEmpty() || apellido.isEmpty() || username.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, completa todos los campos.", "Campos vacíos",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            boolean actualizado = dao.actualizar(usuario.getId(), nombre, apellido, username, email, phone);

            if (actualizado) {
                JOptionPane.showMessageDialog(this, "Usuario actualizado exitosamente.", "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
                ventanaPrincipal.cargarDatosTabla();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo actualizar. Verifica si el username o email ya están en uso.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        add(panelVertical);
        Componentes.ajustarAlto(this, panelVertical, 620);
    }
}