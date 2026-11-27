import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

public abstract class VentanaBase extends JFrame implements Vista {

    protected final UsuarioDAO dao = FabricaDAO.crearUsuarioDAO();

    protected VentanaBase(String titulo, int ancho, int alto, int operacionCierre) {
        super(titulo);
        setSize(ancho, alto);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(operacionCierre);
        getContentPane().setBackground(Tema.FONDO);
        setIconImage(Tema.icono().getImage());
    }

    protected abstract void construir();

    @Override
    public void abrir() {
        construir();
        setVisible(true);
    }

    protected JPanel panelVertical() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Tema.FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(28, 40, 28, 40));
        return panel;
    }
}
