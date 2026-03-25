import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Entorno {
    private int ancho;
    private int alto;
    private Posicion base;
    private List<ObjetoRecolectable> objetos;
    private Map<String, Posicion> posicionesRobots;
    private Map<String, Integer> pasosRobots;
    private Map<String, Integer> entregasRobots;
    private Random random;

    public Entorno(int ancho, int alto, Posicion base) {
        this.ancho = ancho;
        this.alto = alto;
        this.base = base;
        this.objetos = new ArrayList<>();
        this.posicionesRobots = new HashMap<>();
        this.pasosRobots = new HashMap<>();
        this.entregasRobots = new HashMap<>();
        this.random = new Random();
    }

    public void agregarObjeto(ObjetoRecolectable objeto) {
        objetos.add(objeto);
    }

    public void registrarRobot(String nombreRobot, Posicion posicion) {
        posicionesRobots.put(nombreRobot, posicion);
        pasosRobots.put(nombreRobot, 0);
        entregasRobots.put(nombreRobot, 0);
    }

    public Posicion getBase() {
        return base;
    }

    public List<ObjetoRecolectable> getObjetos() {
        return objetos;
    }

    public Map<String, Posicion> getPosicionesRobots() {
        return posicionesRobots;
    }

    public Map<String, Integer> getPasosRobots() {
        return pasosRobots;
    }

    public Map<String, Integer> getEntregasRobots() {
        return entregasRobots;
    }

    public boolean hayObjetosPendientes() {
        for (ObjetoRecolectable objeto : objetos) {
            if (objeto.getEstado().equals("PENDIENTE") || objeto.getEstado().equals("ASIGNADO") || objeto.getEstado().equals("TRANSPORTANDO")) {
                return true;
            }
        }
        return false;
    }

    public boolean posicionOcupadaPorRobot(Posicion posicion) {
        for (Posicion p : posicionesRobots.values()) {
            if (p.getX() == posicion.getX() && p.getY() == posicion.getY()) {
                return true;
            }
        }
        return false;
    }

    public boolean posicionOcupadaPorObjeto(Posicion posicion) {
        for (ObjetoRecolectable objeto : objetos) {
            Posicion p = objeto.getPosicion();
            if (p.getX() == posicion.getX() && p.getY() == posicion.getY()) {
                return true;
            }
        }
        return false;
    }

    public boolean esBase(Posicion posicion) {
        return posicion.getX() == base.getX() && posicion.getY() == base.getY();
    }

    public Posicion generarPosicionAleatoriaLibreParaRobot() {
        Posicion posicion;
        do {
            int x = random.nextInt(ancho);
            int y = random.nextInt(alto);
            posicion = new Posicion(x, y);
        } while (esBase(posicion) || posicionOcupadaPorRobot(posicion));

        return posicion;
    }

    public Posicion generarPosicionAleatoriaLibreParaObjeto() {
        Posicion posicion;
        do {
            int x = random.nextInt(ancho);
            int y = random.nextInt(alto);
            posicion = new Posicion(x, y);
        } while (
                esBase(posicion) ||
                        posicionOcupadaPorRobot(posicion) ||
                        posicionOcupadaPorObjeto(posicion)
        );

        return posicion;
    }

    public ObjetoRecolectable buscarObjetoPendienteMasCercano(Posicion posicionRobot) {
        ObjetoRecolectable masCercano = null;
        int distanciaMinima = Integer.MAX_VALUE;

        for (ObjetoRecolectable objeto : objetos) {
            if (objeto.getEstado().equals("PENDIENTE")) {
                int distancia = posicionRobot.distanciaManhattan(objeto.getPosicion());
                if (distancia < distanciaMinima) {
                    distanciaMinima = distancia;
                    masCercano = objeto;
                }
            }
        }

        return masCercano;
    }

    public ObjetoRecolectable asignarObjetoMasCercano(String nombreRobot) {
        Posicion posicionRobot = posicionesRobots.get(nombreRobot);
        ObjetoRecolectable objeto = buscarObjetoPendienteMasCercano(posicionRobot);

        if (objeto != null) {
            objeto.setEstado("ASIGNADO");
            objeto.setRobotAsignado(nombreRobot);
        }

        return objeto;
    }

    public boolean estaRobotEnPosicion(String nombreRobot, Posicion posicion) {
        Posicion actual = posicionesRobots.get(nombreRobot);
        return actual.getX() == posicion.getX() && actual.getY() == posicion.getY();
    }

    public void moverRobotUnPasoHacia(String nombreRobot, Posicion destino) {
        Posicion actual = posicionesRobots.get(nombreRobot);

        if (actual.getX() < destino.getX()) {
            actual.setX(actual.getX() + 1);
        } else if (actual.getX() > destino.getX()) {
            actual.setX(actual.getX() - 1);
        } else if (actual.getY() < destino.getY()) {
            actual.setY(actual.getY() + 1);
        } else if (actual.getY() > destino.getY()) {
            actual.setY(actual.getY() - 1);
        }

        pasosRobots.put(nombreRobot, pasosRobots.get(nombreRobot) + 1);
        System.out.println(nombreRobot + " se mueve a " + actual);
    }

    public void recogerObjeto(String nombreRobot, ObjetoRecolectable objeto) {
        System.out.println(nombreRobot + " ha recogido " + objeto.getId() + " en " + objeto.getPosicion());
    }

    public void entregarObjeto(String nombreRobot, ObjetoRecolectable objeto) {
        objeto.setEstado("ENTREGADO");
        objeto.setPosicion(new Posicion(base.getX(), base.getY()));
        entregasRobots.put(nombreRobot, entregasRobots.get(nombreRobot) + 1);
        System.out.println(nombreRobot + " ha entregado " + objeto.getId() + " en la base " + base);
    }

    public int getTotalPasos() {
        int total = 0;
        for (int pasos : pasosRobots.values()) {
            total += pasos;
        }
        return total;
    }

    public int getTotalEntregas() {
        int total = 0;
        for (int entregas : entregasRobots.values()) {
            total += entregas;
        }
        return total;
    }

    public void mostrarMetricas() {
        System.out.println("\n=== MÉTRICAS DEL SISTEMA ===");

        System.out.println("Pasos por robot:");
        for (Map.Entry<String, Integer> entry : pasosRobots.entrySet()) {
            System.out.println(" - " + entry.getKey() + ": " + entry.getValue() + " pasos");
        }

        System.out.println("Entregas por robot:");
        for (Map.Entry<String, Integer> entry : entregasRobots.entrySet()) {
            System.out.println(" - " + entry.getKey() + ": " + entry.getValue() + " entregas");
        }

        System.out.println("Total de pasos del sistema: " + getTotalPasos());
        System.out.println("Total de entregas del sistema: " + getTotalEntregas());
        System.out.println("============================");
    }

    public void mostrarEstado() {
        System.out.println("=== ENTORNO ===");
        System.out.println("Tamaño: " + ancho + "x" + alto);
        System.out.println("Base: " + base);

        System.out.println("Robots:");
        for (Map.Entry<String, Posicion> entry : posicionesRobots.entrySet()) {
            System.out.println(" - " + entry.getKey() + " en " + entry.getValue());
        }

        System.out.println("Objetos:");
        for (ObjetoRecolectable objeto : objetos) {
            System.out.println(" - " + objeto);
        }
        System.out.println("================");
    }
}