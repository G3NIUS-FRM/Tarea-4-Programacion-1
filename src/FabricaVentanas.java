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

      /*
      Se utiliza Simple Factory para la escalabilidad del codigo
      Ya que si no lo tuvieramos cada que agregaramos una nueva venta,
      El codigo tendria que hacer todas las conexiones y para hacer un 
      cambio se nos dificultaria mucho
      */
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
