import javax.swing.JFrame;

public final class FabricaVentanas {

    public enum Tipo {
        LOGIN,
        REGISTRO,
        PRINCIPAL
    }

    private FabricaVentanas() {
    }

    public static Vista crear(Tipo tipo) {
        switch (tipo) {
            case LOGIN:
                return new Login();
            case REGISTRO:
                return new Registro();
            case PRINCIPAL:
                return new VentanaPrincipal();
            default:
                throw new IllegalArgumentException("Tipo de ventana no soportado: " + tipo);
        }
    }

    public static VentanaBase crearAgregar(VentanaPrincipal principal) {
        return new AgregarUsuario(principal);
    }

    public static VentanaBase crearEditar(VentanaPrincipal principal, Usuario usuario) {
        return new EditarUsuario(principal, usuario);
    }
}
