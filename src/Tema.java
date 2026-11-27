import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.UIManager;

public class Tema {

    public static final Color FONDO = new Color(0xFFFFFF);
    public static final Color FONDO_SUAVE = new Color(0xF5F8F5);
    public static final Color TEXTO = new Color(0x111111);
    public static final Color TEXTO_SUAVE = new Color(0x6B7280);
    public static final Color VERDE = new Color(0x1B5E20);
    public static final Color VERDE_CLARO = new Color(0x2E7D32);
    public static final Color VERDE_SUAVE = new Color(0xE6F0E7);
    public static final Color BORDE = new Color(0xD3DBD4);
    public static final Color ROJO = new Color(0x8C2F2F);
    public static final Color ROJO_SUAVE = new Color(0xFAEDED);

    public static final Font FUENTE = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font FUENTE_SUBTITULO = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FUENTE_BOTON = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FUENTE_ENLACE = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FUENTE_TABLA = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FUENTE_CABECERA = new Font("Segoe UI", Font.BOLD, 13);

    private static final ImageIcon ICONO = crearIcono();

    static {
        aplicar();
    }

    public static void aplicar() {
        UIManager.put("Panel.background", FONDO);
        UIManager.put("Label.foreground", TEXTO);
        UIManager.put("Label.font", FUENTE);
        UIManager.put("Button.background", FONDO);
        UIManager.put("Button.foreground", TEXTO);
        UIManager.put("Button.font", FUENTE_BOTON);
        UIManager.put("Button.select", VERDE_SUAVE);
        UIManager.put("TextField.background", FONDO);
        UIManager.put("TextField.foreground", TEXTO);
        UIManager.put("TextField.font", FUENTE);
        UIManager.put("TextField.caretForeground", VERDE);
        UIManager.put("PasswordField.background", FONDO);
        UIManager.put("PasswordField.foreground", TEXTO);
        UIManager.put("PasswordField.font", FUENTE);
        UIManager.put("PasswordField.caretForeground", VERDE);
        UIManager.put("OptionPane.background", FONDO);
        UIManager.put("OptionPane.messageForeground", TEXTO);
        UIManager.put("OptionPane.messageFont", FUENTE);
        UIManager.put("OptionPane.buttonFont", FUENTE_BOTON);
        UIManager.put("Table.background", FONDO);
        UIManager.put("Table.foreground", TEXTO);
        UIManager.put("Table.gridColor", BORDE);
        UIManager.put("Table.selectionBackground", new Color(0xCFE8D1));
        UIManager.put("Table.selectionForeground", TEXTO);
        UIManager.put("TableHeader.background", VERDE);
        UIManager.put("TableHeader.foreground", Color.WHITE);
        UIManager.put("TableHeader.font", FUENTE_CABECERA);
        UIManager.put("ScrollPane.background", FONDO);
        UIManager.put("ScrollBar.background", FONDO_SUAVE);
        UIManager.put("ScrollBar.thumb", new Color(0xC2CAC3));
        UIManager.put("ToolTip.background", VERDE);
        UIManager.put("ToolTip.foreground", Color.WHITE);
        UIManager.put("ToolTip.font", FUENTE_SUBTITULO);
    }

    public static ImageIcon icono() {
        return ICONO;
    }

    private static ImageIcon crearIcono() {
        int tam = 64;
        BufferedImage imagen = new BufferedImage(tam, tam, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = imagen.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(VERDE);
        g.fillRoundRect(0, 0, tam, tam, 18, 18);
        g.setColor(Color.WHITE);
        g.fillOval(24, 13, 16, 16);
        g.fillRoundRect(17, 32, 30, 20, 12, 12);
        g.dispose();
        return new ImageIcon(imagen);
    }
}
