import javax.swing.SwingUtilities;

public class Main {

  public static void main(String[] args) {
    //Se utiliza SwingUtilities.invokeLater para delegar la creación de la ventana al hilo encargado de la interfaz gráfica, asegurando que se dibuje de forma segura y sin conflictos con el hilo principal del programa.
      SwingUtilities.invokeLater(() -> {
            Login login = new Login();
            login.setVisible(true);
        });
    }
}