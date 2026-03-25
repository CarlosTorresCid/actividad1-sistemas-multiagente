import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class PanelEntorno extends JPanel {

    private Entorno entorno;
    private final int TAM_CELDA = 50;
    private final int COLUMNAS = 10;
    private final int FILAS = 10;
    private final int ANCHO_LEYENDA = 220;

    private final Map<String, Color> coloresRobots;

    public PanelEntorno(Entorno entorno) {
        this.entorno = entorno;
        this.coloresRobots = new HashMap<>();

        // Colores base para robots
        coloresRobots.put("robot1", new Color(52, 152, 219));   // azul
        coloresRobots.put("robot2", new Color(46, 204, 113));   // verde
        coloresRobots.put("robot3", new Color(155, 89, 182));   // morado
        coloresRobots.put("robot4", new Color(230, 126, 34));   // naranja
        coloresRobots.put("robot5", new Color(231, 76, 60));    // rojo
        coloresRobots.put("robot6", new Color(26, 188, 156));   // turquesa

        setPreferredSize(new Dimension(COLUMNAS * TAM_CELDA + ANCHO_LEYENDA, FILAS * TAM_CELDA));
        setBackground(Color.WHITE);
    }

    public void setEntorno(Entorno entorno) {
        this.entorno = entorno;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (entorno == null) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        dibujarRejilla(g2);
        dibujarBase(g2);
        dibujarObjetos(g2);
        dibujarRobots(g2);
        dibujarLeyenda(g2);
    }

    private void dibujarRejilla(Graphics2D g2) {
        g2.setColor(new Color(220, 220, 220));

        for (int i = 0; i <= COLUMNAS; i++) {
            g2.drawLine(i * TAM_CELDA, 0, i * TAM_CELDA, FILAS * TAM_CELDA);
        }

        for (int i = 0; i <= FILAS; i++) {
            g2.drawLine(0, i * TAM_CELDA, COLUMNAS * TAM_CELDA, i * TAM_CELDA);
        }
    }

    private void dibujarBase(Graphics2D g2) {
        Posicion base = entorno.getBase();

        int x = base.getX() * TAM_CELDA;
        int y = base.getY() * TAM_CELDA;

        g2.setColor(new Color(241, 196, 15));
        g2.fillRect(x + 2, y + 2, TAM_CELDA - 4, TAM_CELDA - 4);

        g2.setColor(Color.BLACK);
        g2.drawRect(x + 2, y + 2, TAM_CELDA - 4, TAM_CELDA - 4);
        g2.drawString("BASE", x + 8, y + 28);
    }

    private void dibujarObjetos(Graphics2D g2) {
        for (ObjetoRecolectable objeto : entorno.getObjetos()) {
            Posicion p = objeto.getPosicion();

            int x = p.getX() * TAM_CELDA;
            int y = p.getY() * TAM_CELDA;

            switch (objeto.getEstado()) {
                case "PENDIENTE":
                    g2.setColor(new Color(231, 76, 60));
                    break;
                case "ASIGNADO":
                    g2.setColor(new Color(243, 156, 18));
                    break;
                case "TRANSPORTANDO":
                    g2.setColor(new Color(211, 84, 0));
                    break;
                case "ENTREGADO":
                    g2.setColor(new Color(39, 174, 96));
                    break;
                default:
                    g2.setColor(Color.GRAY);
            }

            g2.fillOval(x + 10, y + 10, 30, 30);
            g2.setColor(Color.BLACK);
            g2.drawOval(x + 10, y + 10, 30, 30);

            g2.setFont(new Font("Arial", Font.BOLD, 11));
            g2.drawString(objeto.getId(), x + 14, y + 28);
        }
    }

    private void dibujarRobots(Graphics2D g2) {
        for (Map.Entry<String, Posicion> entry : entorno.getPosicionesRobots().entrySet()) {
            String nombreRobot = entry.getKey();
            Posicion p = entry.getValue();

            int x = p.getX() * TAM_CELDA;
            int y = p.getY() * TAM_CELDA;

            Color colorRobot = coloresRobots.getOrDefault(nombreRobot, Color.CYAN);

            g2.setColor(colorRobot);
            g2.fillRoundRect(x + 5, y + 5, 40, 40, 10, 10);

            g2.setColor(Color.BLACK);
            g2.drawRoundRect(x + 5, y + 5, 40, 40, 10, 10);

            g2.setFont(new Font("Arial", Font.BOLD, 12));
            g2.drawString(nombreRobot.replace("robot", "R"), x + 12, y + 25);
        }
    }

    private void dibujarLeyenda(Graphics2D g2) {
        int inicioX = COLUMNAS * TAM_CELDA + 15;
        int y = 25;

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 15));
        g2.drawString("Leyenda", inicioX, y);

        y += 25;
        g2.setFont(new Font("Arial", Font.PLAIN, 13));

        dibujarItemLeyenda(g2, inicioX, y, new Color(241, 196, 15), "Base");
        y += 25;
        dibujarItemLeyenda(g2, inicioX, y, new Color(231, 76, 60), "Objeto pendiente");
        y += 25;
        dibujarItemLeyenda(g2, inicioX, y, new Color(243, 156, 18), "Objeto asignado");
        y += 25;
        dibujarItemLeyenda(g2, inicioX, y, new Color(211, 84, 0), "Transportando");
        y += 25;
        dibujarItemLeyenda(g2, inicioX, y, new Color(39, 174, 96), "Entregado");

        y += 40;
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 15));
        g2.drawString("Robots", inicioX, y);

        y += 25;
        g2.setFont(new Font("Arial", Font.PLAIN, 13));

        for (String robot : entorno.getPosicionesRobots().keySet()) {
            Color colorRobot = coloresRobots.getOrDefault(robot, Color.CYAN);
            dibujarItemLeyenda(g2, inicioX, y, colorRobot, robot);
            y += 25;
        }

        y += 20;
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 14));
        g2.drawString("Métricas", inicioX, y);

        y += 25;
        g2.setFont(new Font("Arial", Font.PLAIN, 13));
        g2.drawString("Pasos totales: " + entorno.getTotalPasos(), inicioX, y);

        y += 20;
        g2.drawString("Entregas: " + entorno.getTotalEntregas(), inicioX, y);
    }

    private void dibujarItemLeyenda(Graphics2D g2, int x, int y, Color color, String texto) {
        g2.setColor(color);
        g2.fillRect(x, y - 12, 15, 15);

        g2.setColor(Color.BLACK);
        g2.drawRect(x, y - 12, 15, 15);
        g2.drawString(texto, x + 25, y);
    }
}