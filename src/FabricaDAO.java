public final class FabricaDAO {

  /*Utilizo el patron Simple Factory debido a que si queremos escalar el 
  codigo, se requiere estandarizar con interfaces las funciones
  */
  private FabricaDAO() {
  }
    
  /*
  Aqui podemos ver tiene que retornar un objeto de la interfaz para que 
  el futuro codigo, utilizo las funciones que definimos en la interfaz
  
  Con esto ya podriamos hacer distintas implementaciones como en otras
  base de datos como postgres o sqlite
  */
    public static UsuarioDAO crearUsuarioDAO() {
        return new UsuarioDAOImpl();
    }
}
