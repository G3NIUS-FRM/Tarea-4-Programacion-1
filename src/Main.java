import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        Runtime.getRuntime().addShutdownHook(new Thread(Conexion::cerrar));

        SwingUtilities.invokeLater(() -> FabricaVentanas.crear(FabricaVentanas.Tipo.LOGIN).abrir());
    }
}
