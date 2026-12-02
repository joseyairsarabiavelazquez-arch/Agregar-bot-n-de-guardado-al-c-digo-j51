import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class j51_mouseEventColores extends JPanel {

    private Color colorActual = new Color(30, 100, 220);
    private final Color fondoLienzo = new Color(250, 248, 238);

    private final List<Trazo> trazos = new ArrayList<>();
    private Trazo trazoActual;

    // Clase para guardar cada trazo realizado
    private static class Trazo {
        Color color;
        Path2D ruta;

        Trazo(Color color, int x, int y) {
            this.color = color;
            ruta = new Path2D.Double();
            ruta.moveTo(x, y);
        }
    }

    // Constructor del lienzo
    public j51_mouseEventColores() {

        setBackground(fondoLienzo);
        setOpaque(true);

        setCursor(Cursor.getPredefinedCursor(
                Cursor.CROSSHAIR_CURSOR));

        MouseAdapter adaptadorRaton = new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {
                trazoActual = new Trazo(
                        colorActual, e.getX(), e.getY());

                trazos.add(trazoActual);
                repaint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {

                if (trazoActual != null) {
                    trazoActual.ruta.lineTo(
                            e.getX(), e.getY());

                    repaint();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                trazoActual = null;
            }
        };

        addMouseListener(adaptadorRaton);
        addMouseMotionListener(adaptadorRaton);
    }

    // Cambiar el color del pincel
    public void setColorActual(Color nuevoColor) {
        colorActual = nuevoColor;
    }

    // Dibujar los trazos en el lienzo
    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setStroke(new BasicStroke(
                5,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND));

        for (Trazo trazo : trazos) {
            g2.setColor(trazo.color);
            g2.draw(trazo.ruta);
        }

        g2.dispose();
    }

    // Guardar el dibujo como imagen PNG
    private void guardarDibujo(Component parent) {

        JFileChooser selector = new JFileChooser();

        selector.setDialogTitle("Guardar dibujo");
        selector.setSelectedFile(
                new File("mi_dibujo.png"));

        if (selector.showSaveDialog(parent)
                == JFileChooser.APPROVE_OPTION) {

            File archivo = selector.getSelectedFile();

            String ruta = archivo.getAbsolutePath();

            if (!ruta.toLowerCase().endsWith(".png")) {
                archivo = new File(ruta + ".png");
            }

            BufferedImage imagen = new BufferedImage(
                    getWidth(),
                    getHeight(),
                    BufferedImage.TYPE_INT_RGB);

            Graphics2D g2 = imagen.createGraphics();

            g2.setColor(fondoLienzo);

            g2.fillRect(
                    0, 0,
                    imagen.getWidth(),
                    imagen.getHeight());

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setStroke(new BasicStroke(
                    5,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND));

            for (Trazo trazo : trazos) {
                g2.setColor(trazo.color);
                g2.draw(trazo.ruta);
            }

            g2.dispose();

            try {

                ImageIO.write(
                        imagen, "png", archivo);

                JOptionPane.showMessageDialog(
                        parent,
                        "Dibujo guardado correctamente:\n"
                                + archivo.getAbsolutePath());

            } catch (IOException ex) {

                JOptionPane.showMessageDialog(
                        parent,
                        "No se pudo guardar el dibujo.\n"
                                + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Crear icono personalizado para la ventana
    private static Image crearIcono() {

        BufferedImage icono = new BufferedImage(
                64, 64,
                BufferedImage.TYPE_INT_ARGB);

        Graphics2D g = icono.createGraphics();

        g.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(40, 90, 160));

        g.fillRoundRect(
                3, 3, 58, 58,
                14, 14);

        g.setColor(Color.WHITE);

        g.setStroke(new BasicStroke(
                5,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND));

        g.drawLine(18, 45, 43, 20);

        g.setColor(new Color(255, 190, 45));
        g.fillOval(36, 11, 15, 15);

        g.setColor(new Color(245, 100, 90));
        g.fillOval(12, 39, 12, 12);

        g.dispose();

        return icono;
    }

    // Método principal
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame ventana = new JFrame(
                    "j51 - Mini Paint de Colores");

            ventana.setDefaultCloseOperation(
                    JFrame.EXIT_ON_CLOSE);

            ventana.setSize(750, 550);

            ventana.setMinimumSize(
                    new Dimension(600, 450));

            ventana.setLocationRelativeTo(null);

            // Icono personalizado
            ventana.setIconImage(crearIcono());

            // Fondo de la ventana
            ventana.getContentPane().setBackground(
                    new Color(225, 235, 245));

            ventana.setLayout(
                    new BorderLayout(8, 8));

            // Crear lienzo
            j51_mouseEventColores lienzo =
                    new j51_mouseEventColores();

            lienzo.setBorder(
                    BorderFactory.createLineBorder(
                            new Color(100, 125, 150), 2));

            ventana.add(
                    lienzo, BorderLayout.CENTER);

            // Panel superior
            JPanel panelSuperior =
                    new JPanel(new BorderLayout(8, 8));

            panelSuperior.setBackground(
                    new Color(225, 235, 245));

            panelSuperior.setBorder(
                    BorderFactory.createEmptyBorder(
                            10, 12, 5, 12));

            // Título con fuente diferente
            JLabel titulo = new JLabel(
                    "MI MINI PAINT",
                    SwingConstants.CENTER);

            titulo.setFont(
                    new Font(
                            "Serif",
                            Font.BOLD | Font.ITALIC,
                            27));

            titulo.setForeground(
                    new Color(35, 65, 110));

            panelSuperior.add(
                    titulo, BorderLayout.NORTH);

            // Barra de colores
            JPanel barraColores =
                    new JPanel(new FlowLayout(
                            FlowLayout.CENTER, 10, 8));

            barraColores.setBackground(
                    new Color(225, 235, 245));

            JLabel etiqueta =
                    new JLabel("Color del pincel:");

            etiqueta.setFont(
                    new Font(
                            "SansSerif",
                            Font.BOLD,
                            14));

            barraColores.add(etiqueta);

            // Cinco colores
            agregarBotonColor(
                    barraColores,
                    lienzo,
                    "Azul",
                    new Color(30, 100, 220));

            agregarBotonColor(
                    barraColores,
                    lienzo,
                    "Rojo",
                    new Color(220, 55, 55));

            agregarBotonColor(
                    barraColores,
                    lienzo,
                    "Verde",
                    new Color(35, 150, 75));

            agregarBotonColor(
                    barraColores,
                    lienzo,
                    "Morado",
                    new Color(140, 65, 190));

            agregarBotonColor(
                    barraColores,
                    lienzo,
                    "Naranja",
                    new Color(240, 135, 25));

            // Botón guardar
            JButton btnGuardar =
                    new JButton("Guardar dibujo");

            btnGuardar.setFont(
                    new Font(
                            "SansSerif",
                            Font.BOLD,
                            13));

            btnGuardar.setBackground(
                    new Color(45, 115, 85));

            btnGuardar.setForeground(Color.WHITE);

            btnGuardar.setFocusPainted(false);

            btnGuardar.addActionListener(
                    e -> lienzo.guardarDibujo(ventana));

            barraColores.add(btnGuardar);

            panelSuperior.add(
                    barraColores,
                    BorderLayout.CENTER);

            ventana.add(
                    panelSuperior,
                    BorderLayout.NORTH);

            // Mensaje inferior
            JLabel mensaje = new JLabel(
                    "  Dibuja con el ratón sobre el área clara.  ");

            ventana.add(
                    mensaje,
                    BorderLayout.SOUTH);

            ventana.setVisible(true);
        });
    }

    // Método para crear botones de colores
    private static void agregarBotonColor(
            JPanel panel,
            j51_mouseEventColores lienzo,
            String nombre,
            Color color) {

        JButton boton = new JButton(nombre);

        boton.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        13));

        boton.setBackground(color);

        boton.setForeground(Color.WHITE);

        boton.setFocusPainted(false);

        boton.addActionListener(
                e -> lienzo.setColorActual(color));

        panel.add(boton);
    }
}