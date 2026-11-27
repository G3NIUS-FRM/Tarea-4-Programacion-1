public final class FabricaDAO {

    private FabricaDAO() {
    }

    public static UsuarioDAO crearUsuarioDAO() {
        return new UsuarioDAOImpl();
    }
}
