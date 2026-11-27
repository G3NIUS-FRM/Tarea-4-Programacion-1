import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;

public class VentanaPrincipal extends VentanaBase {

    private JTable tablaUsuarios;
    private DefaultTableModel modeloTabla;

    public VentanaPrincipal() {
        super("Gestión de Usuarios", 1080, 720, JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
    }

    @Override
    protected void construir() {
        String[] columnas = {"ID", "Nombre", "Apellido", "Username", "Email", "Telefono"};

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

        add(panelCabecera(), BorderLayout.NORTH);
        add(panelBotones(), BorderLayout.SOUTH);

        cargarDatosTabla();
    }

    private JPanel panelCabecera() {
        JPanel panelCabecera = new JPanel(new BorderLayout());
        panelCabecera.setBackground(Tema.FONDO);
        panelCabecera.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, 0, 2, 0, Tema.VERDE),
            BorderFactory.createEmptyBorder(18, 24, 18, 24)));

        JPanel textosCabecera = new JPanel();
        textosCabecera.setLayout(new BoxLayout(textosCabecera, BoxLayout.Y_AXIS));
        textosCabecera.setOpaque(false);

        JLabel lblTitulo = Componentes.crearTitulo("Gestión de Usuarios");
        lblTitulo.setAlignmentX(0.5f);
        JLabel lblSubtitulo = Componentes.crearSubtitulo("Consulta, agrega, edita y elimina los usuarios del sistema");
        lblSubtitulo.setAlignmentX(0.5f);

        textosCabecera.add(lblTitulo);
        textosCabecera.add(Box.createRigidArea(new Dimension(0, 4)));
        textosCabecera.add(lblSubtitulo);
        panelCabecera.add(textosCabecera, BorderLayout.WEST);

        return panelCabecera;
    }

    private JPanel panelBotones() {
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

        btnAgregar.addActionListener(e -> FabricaVentanas.crearAgregar(this).setVisible(true));

        btnActualizar.addActionListener(e -> cargarDatosTabla());

        btnEliminar.addActionListener(e -> eliminarUsuarioSeleccionado());

        btnEditar.addActionListener(e -> editarUsuarioSeleccionado());

        btnCerrarSesion.addActionListener(e -> {
            FabricaVentanas.crear(FabricaVentanas.Tipo.LOGIN).abrir();
            dispose();
        });

        return panelBotones;
    }

    private void eliminarUsuarioSeleccionado() {
        int filaSeleccionada = tablaUsuarios.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, selecciona un usuario de la tabla primero.", "Aviso",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idUsuario = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
        String nombre = (String) modeloTabla.getValueAt(filaSeleccionada, 1);

        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Seguro que deseas eliminar a " + nombre + "?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        if (dao.eliminarUsuario(idUsuario)) {
            JOptionPane.showMessageDialog(this, "El usuario se ha eliminado exitosamente", "Eliminado correctamente",
                JOptionPane.INFORMATION_MESSAGE);
            cargarDatosTabla();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo eliminar el usuario.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editarUsuarioSeleccionado() {
        int filaSeleccionada = tablaUsuarios.getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un usuario de la tabla para editar.", "Aviso",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
        String nombre = (String) modeloTabla.getValueAt(filaSeleccionada, 1);
        String apellido = (String) modeloTabla.getValueAt(filaSeleccionada, 2);
        String username = (String) modeloTabla.getValueAt(filaSeleccionada, 3);
        String email = (String) modeloTabla.getValueAt(filaSeleccionada, 4);
        String phone = (String) modeloTabla.getValueAt(filaSeleccionada, 5);

        Usuario usuarioSeleccionado = new Usuario(id, nombre, apellido, username, email, phone);

        FabricaVentanas.crearEditar(this, usuarioSeleccionado).setVisible(true);
    }

    public void cargarDatosTabla() {
        modeloTabla.setRowCount(0);
        List<Usuario> listaUsuarios = dao.getUsuarios();
        for (Usuario u : listaUsuarios) {
            modeloTabla.addRow(new Object[]{
                u.getId(),
                u.getNombre(),
                u.getApellido(),
                u.getUsername(),
                u.getEmail(),
                u.getPhoneNumber()
            });
        }
    }
}
