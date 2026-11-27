import java.awt.GridBagLayout;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

public abstract class VentanaBase extends JFrame implements Vista {

    private boolean construida;
    

    /*
    Creamos la instancia de UsuarioDAO aqui ya que nos permite reciclar
    mucho codigo, como por ejemplo no instanciandolo en cada ventana para
    */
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
        if (!construida) {
            construida = true;
            construir();
        }
        setVisible(true);
    }

    protected JPanel panelVertical() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Tema.FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(28, 40, 28, 40));
        return panel;
    }

    protected void montarFormulario(JPanel panel) {
        setLayout(new GridBagLayout());
        add(panel);
    }
}
