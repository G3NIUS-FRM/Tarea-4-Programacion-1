import javax.swing.*;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import java.awt.*;

public class VentanaPrincipal extends JFrame {


  private JTable tablaUsuarios;
  private DefaultTableModel modeloTabla;
  private UsuarioDAO dao = new UsuarioDAO();

  public VentanaPrincipal() {
    setTitle("Gestión de Usuarios");
    setSize(1080, 720);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout(10, 10));
    getContentPane().setBackground(Tema.FONDO);
    setIconImage(Tema.icono().getImage());

    String[] columnas = { "ID", "Nombre", "Apellido", "Username", "Email", "Telefono" };

    //Se crea el modelo para que el usuario no pueda sobre escribir en la tabla
    modeloTabla = new DefaultTableModel(columnas, 0) {
      @Override
      public boolean isCellEditable(int row, int column) {
        return false;
      }
    };

    tablaUsuarios = new JTable(modeloTabla);
    tablaUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    Componentes.estiloTabla(tablaUsuarios);

    JScrollPane scrollPane = new JScrollPane(tablaUsuarios);
    scrollPane.setBorder(BorderFactory.createEmptyBorder(4, 24, 4, 24));
    scrollPane.getViewport().setBackground(Tema.FONDO);
    add(scrollPane, BorderLayout.CENTER);

    JPanel panelCabecera = new JPanel(new BorderLayout());
    panelCabecera.setBackground(Tema.FONDO);
    panelCabecera.setBorder(BorderFactory.createCompoundBorder(
        new MatteBorder(0, 0, 2, 0, Tema.VERDE),
        BorderFactory.createEmptyBorder(18, 24, 18, 24)));

    JPanel textosCabecera = new JPanel();
    textosCabecera.setLayout(new BoxLayout(textosCabecera, BoxLayout.Y_AXIS));
    textosCabecera.setOpaque(false);

    JLabel lblTitulo = new JLabel("Gestión de Usuarios");
    lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
    lblTitulo.setForeground(Tema.TEXTO);

    JLabel lblSubtitulo = new JLabel("Consulta, agrega, edita y elimina los usuarios del sistema");
    lblSubtitulo.setFont(Tema.FUENTE_SUBTITULO);
    lblSubtitulo.setForeground(Tema.TEXTO_SUAVE);

    textosCabecera.add(lblTitulo);
    textosCabecera.add(Box.createRigidArea(new Dimension(0, 4)));
    textosCabecera.add(lblSubtitulo);
    panelCabecera.add(textosCabecera, BorderLayout.WEST);
    add(panelCabecera, BorderLayout.NORTH);

    JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 14));
    panelBotones.setBackground(Tema.FONDO);
    panelBotones.setBorder(BorderFactory.createCompoundBorder(
        new MatteBorder(1, 0, 0, 0, Tema.BORDE),
        BorderFactory.createEmptyBorder(12, 16, 14, 16)));

    JButton btnAgregar = new JButton("Agregar");
    JButton btnEditar = new JButton("Editar");
    JButton btnEliminar = new JButton("Eliminar");
    JButton btnActualizar = new JButton("Actualizar");
    JButton btnCerrarSesion = new JButton("Cerrar Sesión");

    Componentes.botonPrimario(btnAgregar);
    Componentes.botonSecundario(btnEditar);
    Componentes.botonSecundario(btnActualizar);
    Componentes.botonPeligro(btnEliminar);
    Componentes.botonSecundario(btnCerrarSesion);

    panelBotones.add(btnAgregar);
    panelBotones.add(btnEditar);
    panelBotones.add(btnEliminar);
    panelBotones.add(btnActualizar);
    panelBotones.add(btnCerrarSesion);

    add(panelBotones, BorderLayout.SOUTH);
    cargarDatosTabla();

    btnAgregar.addActionListener(e -> {
      new AgregarUsuario(this).setVisible(true);
    });

    btnActualizar.addActionListener(e -> {
      cargarDatosTabla();
    });

    btnEliminar.addActionListener(e -> {
      int filaSeleccionada = tablaUsuarios.getSelectedRow();
      if (filaSeleccionada != -1) {
        int idUsuario = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
        boolean eliminado = dao.eliminarUsuario(idUsuario);

        if (eliminado) {
          JOptionPane.showMessageDialog(this, "El usuario se ha eliminado exitosamente", "Eliminado Correctamente",
              JOptionPane.INFORMATION_MESSAGE);
          cargarDatosTabla();
        }

      } else {
        JOptionPane.showMessageDialog(this, "Por favor, selecciona un usuario de la tabla primero.");
      }
    });

    btnEditar.addActionListener(e -> {
      int filaSeleccionada = tablaUsuarios.getSelectedRow();

      if (filaSeleccionada == -1) {
        JOptionPane.showMessageDialog(this, "Selecciona un usuario de la tabla para editar.", "Aviso",
                JOptionPane.WARNING_MESSAGE);
        return;
      }

      // Extraer los datos de la fila seleccionada según el orden de tus columnas
      int id = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
      String nombre = (String) modeloTabla.getValueAt(filaSeleccionada, 1);
      String apellido = (String) modeloTabla.getValueAt(filaSeleccionada, 2);
      String username = (String) modeloTabla.getValueAt(filaSeleccionada, 3);
      String email = (String) modeloTabla.getValueAt(filaSeleccionada, 4);
      String phone = (String) modeloTabla.getValueAt(filaSeleccionada, 5);

      Usuario usuarioSeleccionado = new Usuario(id, nombre, apellido, username, email, phone);

      new EditarUsuario(this, usuarioSeleccionado).setVisible(true);
    });

    
    btnCerrarSesion.addActionListener(e -> {
      new Login().setVisible(true);
      dispose();
    }); 
  }

  public void cargarDatosTabla() {
    modeloTabla.setRowCount(0);
    List<Usuario> listaUsuarios = dao.getUsuarios();
    for (Usuario u : listaUsuarios) {
      Object[] fila = {
        u.getId(),
        u.getNombre(),
        u.getApellido(),
        u.getUsername(),
        u.getEmail(),
        u.getPhoneNumber() 
      };
      modeloTabla.addRow(fila);
    }
  }

}