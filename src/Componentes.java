import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;

public class Componentes {

    public static final int ANCHO_COLUMNA = 260;

    public static JTextField crearCampoTexto(JPanel panel, String texto_label, boolean esPassword) {
        JLabel label = new JLabel(texto_label);
        label.setFont(Tema.FUENTE);
        label.setForeground(Tema.TEXTO);
        label.setHorizontalAlignment(SwingConstants.LEFT);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setBorder(new EmptyBorder(0, 11, 0, 0));
        anchoColumna(label, 22);

        JTextField campo = esPassword ? new JPasswordField(20) : new JTextField(20);
        campo.setFont(Tema.FUENTE);
        campo.setForeground(Tema.TEXTO);
        campo.setBackground(Tema.FONDO);
        campo.setCaretColor(Tema.VERDE);
        campo.setAlignmentX(Component.CENTER_ALIGNMENT);
        campo.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Tema.BORDE, 1, true),
            new EmptyBorder(6, 10, 6, 10)));
        anchoColumna(campo, 36);

        panel.add(label);
        panel.add(Box.createRigidArea(new Dimension(0, 4)));
        panel.add(campo);
        panel.add(Box.createRigidArea(new Dimension(0, 12)));

        return campo;
    }

    public static JLabel crearTitulo(String texto) {
        JLabel titulo = new JLabel(texto);
        titulo.setFont(Tema.FUENTE_TITULO);
        titulo.setForeground(Tema.TEXTO);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        anchoColumna(titulo, titulo.getPreferredSize().height);
        return titulo;
    }

    public static JLabel crearSubtitulo(String texto) {
        JLabel subtitulo = new JLabel(texto);
        subtitulo.setFont(Tema.FUENTE_SUBTITULO);
        subtitulo.setForeground(Tema.TEXTO_SUAVE);
        subtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        anchoColumna(subtitulo, subtitulo.getPreferredSize().height);
        return subtitulo;
    }

    public static void anchoColumna(JComponent componente, int alto) {
        componente.setMinimumSize(new Dimension(ANCHO_COLUMNA, alto));
        componente.setPreferredSize(new Dimension(ANCHO_COLUMNA, alto));
        componente.setMaximumSize(new Dimension(ANCHO_COLUMNA, alto));
    }

    public static JPanel crearSeparador() {
        JPanel separador = new JPanel();
        separador.setBackground(Tema.VERDE);
        separador.setPreferredSize(new Dimension(64, 3));
        separador.setMaximumSize(new Dimension(64, 3));
        separador.setAlignmentX(Component.CENTER_ALIGNMENT);
        return separador;
    }

    public static void ajustarAlto(JFrame ventana, JPanel contenido, int altoMinimo) {
        int alto = Math.max(altoMinimo, contenido.getPreferredSize().height + 40);
        ventana.setSize(ventana.getWidth(), alto);
    }

    public static void botonPrimario(JButton boton) {
        boton.setFont(Tema.FUENTE_BOTON);
        boton.setBackground(Tema.VERDE);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setBorderPainted(false);
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.setBorder(new EmptyBorder(11, 26, 11, 26));
        boton.setMaximumSize(new Dimension(260, 46));
        boton.setAlignmentX(Component.CENTER_ALIGNMENT);
        colorAlPasar(boton, Tema.VERDE, Tema.VERDE_CLARO);
    }

    public static void botonSecundario(JButton boton) {
        boton.setFont(Tema.FUENTE_BOTON);
        boton.setBackground(Tema.FONDO);
        boton.setForeground(Tema.VERDE);
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setBorderPainted(true);
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Tema.VERDE, 1, true),
            new EmptyBorder(10, 24, 10, 24)));
        boton.setMaximumSize(new Dimension(260, 46));
        boton.setAlignmentX(Component.CENTER_ALIGNMENT);
        colorAlPasar(boton, Tema.FONDO, Tema.VERDE_SUAVE);
    }

    public static void botonPeligro(JButton boton) {
        boton.setFont(Tema.FUENTE_BOTON);
        boton.setBackground(Tema.FONDO);
        boton.setForeground(Tema.ROJO);
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setBorderPainted(true);
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Tema.ROJO, 1, true),
            new EmptyBorder(10, 24, 10, 24)));
        boton.setMaximumSize(new Dimension(260, 46));
        boton.setAlignmentX(Component.CENTER_ALIGNMENT);
        colorAlPasar(boton, Tema.FONDO, Tema.ROJO_SUAVE);
    }

    public static void botonEnlace(JButton boton) {
        boton.setFont(Tema.FUENTE_ENLACE);
        boton.setForeground(Tema.VERDE);
        boton.setFocusPainted(false);
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setOpaque(false);
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.setBorder(new EmptyBorder(10, 14, 10, 14));
        boton.setMaximumSize(new Dimension(ANCHO_COLUMNA, 40));
        boton.setAlignmentX(Component.CENTER_ALIGNMENT);
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setForeground(Tema.VERDE_CLARO);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setForeground(Tema.VERDE);
            }
        });
    }

    public static void estiloTabla(JTable tabla) {
        tabla.setFont(Tema.FUENTE_TABLA);
        tabla.setForeground(Tema.TEXTO);
        tabla.setBackground(Tema.FONDO);
        tabla.setGridColor(Tema.BORDE);
        tabla.setShowVerticalLines(true);
        tabla.setShowHorizontalLines(true);
        tabla.setIntercellSpacing(new Dimension(0, 1));
        tabla.setRowHeight(32);
        tabla.setSelectionBackground(new Color(0xCFE8D1));
        tabla.setSelectionForeground(Tema.TEXTO);
        tabla.setFillsViewportHeight(true);
        tabla.getTableHeader().setBackground(Tema.VERDE);
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(Tema.FUENTE_CABECERA);
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 38));
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.getTableHeader().setDefaultRenderer(new RenderizadorCabecera());
        tabla.setDefaultRenderer(Object.class, new RenderizadorCeldas());
    }

    private static void colorAlPasar(JButton boton, Color normal, Color hover) {
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(hover);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(normal);
            }
        });
    }

    static class RenderizadorCeldas extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionado,
            boolean conFoco, int fila, int columna) {
            Component componente = super.getTableCellRendererComponent(tabla, valor, seleccionado, conFoco, fila,
                columna);
            setFont(Tema.FUENTE_TABLA);
            setForeground(Tema.TEXTO);
            setBorder(new EmptyBorder(0, 12, 0, 12));
            if (seleccionado) {
                setBackground(new Color(0xCFE8D1));
            } else {
                setBackground(fila % 2 == 0 ? Tema.FONDO : Tema.FONDO_SUAVE);
            }
            return componente;
        }
    }

    static class RenderizadorCabecera extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionado,
            boolean conFoco, int fila, int columna) {
            Component componente = super.getTableCellRendererComponent(tabla, valor, seleccionado, conFoco, fila,
                columna);
            setFont(Tema.FUENTE_CABECERA);
            setForeground(Color.WHITE);
            setBackground(Tema.VERDE);
            setHorizontalAlignment(SwingConstants.LEFT);
            setBorder(new EmptyBorder(0, 12, 0, 12));
            return componente;
        }
    }
}
