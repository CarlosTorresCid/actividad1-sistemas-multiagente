import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);

            Entorno entorno = new Entorno(10, 10, new Posicion(0, 0));

            System.out.println("Número de robots:");
            int numRobots = Integer.parseInt(scanner.nextLine());

            System.out.println("Número de objetos:");
            int numObjetos = Integer.parseInt(scanner.nextLine());

            for (int i = 1; i <= numRobots; i++) {
                Posicion posicionAleatoria = entorno.generarPosicionAleatoriaLibreParaRobot();
                entorno.registrarRobot("robot" + i, posicionAleatoria);
            }

            for (int i = 1; i <= numObjetos; i++) {
                Posicion posicionAleatoria = entorno.generarPosicionAleatoriaLibreParaObjeto();
                entorno.agregarObjeto(new ObjetoRecolectable("O" + i, posicionAleatoria));
            }

            System.out.println("\n=== ESTADO INICIAL DEL ENTORNO ===");
            entorno.mostrarEstado();

            VentanaSimulacion ventana = new VentanaSimulacion(entorno);

            // Estado de cada robot
            Map<String, ObjetoRecolectable> tareaActual = new HashMap<>();
            Map<String, Boolean> transportando = new HashMap<>();

            for (String robot : entorno.getPosicionesRobots().keySet()) {
                tareaActual.put(robot, null);
                transportando.put(robot, false);
            }

            int turno = 1;

            while (entorno.hayObjetosPendientes() || hayRobotsOcupados(tareaActual)) {
                System.out.println("\n==============================");
                System.out.println("         TURNO " + turno);
                System.out.println("==============================");

                for (String robot : entorno.getPosicionesRobots().keySet()) {

                    // Si el robot está libre, se le asigna un objeto
                    if (tareaActual.get(robot) == null) {
                        ObjetoRecolectable nuevoObjeto = entorno.asignarObjetoMasCercano(robot);
                        if (nuevoObjeto != null) {
                            tareaActual.put(robot, nuevoObjeto);
                            transportando.put(robot, false);
                            System.out.println(robot + " recibe tarea: " + nuevoObjeto.getId());
                        }
                    }

                    ObjetoRecolectable objeto = tareaActual.get(robot);

                    if (objeto == null) {
                        continue;
                    }

                    Posicion posicionRobot = entorno.getPosicionesRobots().get(robot);

                    // Si aún no lo transporta, va al objeto
                    if (!transportando.get(robot)) {
                        if (!entorno.estaRobotEnPosicion(robot, objeto.getPosicion())) {
                            entorno.moverRobotUnPasoHacia(robot, objeto.getPosicion());

                            // El objeto aún no se mueve, porque no ha sido recogido
                        } else {
                            entorno.recogerObjeto(robot, objeto);
                            transportando.put(robot, true);
                            objeto.setEstado("TRANSPORTANDO");
                            objeto.setPosicion(new Posicion(posicionRobot.getX(), posicionRobot.getY()));
                        }
                    }
                    // Si ya lo transporta, va a la base
                    else {
                        if (!entorno.estaRobotEnPosicion(robot, entorno.getBase())) {
                            entorno.moverRobotUnPasoHacia(robot, entorno.getBase());

                            // El objeto se mueve con el robot
                            Posicion nuevaPosRobot = entorno.getPosicionesRobots().get(robot);
                            objeto.setPosicion(new Posicion(nuevaPosRobot.getX(), nuevaPosRobot.getY()));
                        } else {
                            entorno.entregarObjeto(robot, objeto);
                            tareaActual.put(robot, null);
                            transportando.put(robot, false);
                        }
                    }
                }

                ventana.actualizarEntorno(entorno);

                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                turno++;
            }

            System.out.println("\n=== ESTADO FINAL DEL ENTORNO ===");
            entorno.mostrarEstado();
            entorno.mostrarMetricas();

            Runtime runtime = Runtime.instance();
            Profile profile = new ProfileImpl();
            profile.setParameter(Profile.GUI, "true");

            AgentContainer container = runtime.createMainContainer(profile);

            AgentController coordinador = container.createNewAgent(
                    "coordinador",
                    CoordinadorAgent.class.getName(),
                    null
            );
            coordinador.start();

            for (String robot : entorno.getPosicionesRobots().keySet()) {
                AgentController agenteRobot = container.createNewAgent(
                        robot,
                        RobotAgent.class.getName(),
                        null
                );
                agenteRobot.start();
            }

            System.out.println("\nSistema multiagente iniciado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean hayRobotsOcupados(Map<String, ObjetoRecolectable> tareaActual) {
        for (ObjetoRecolectable objeto : tareaActual.values()) {
            if (objeto != null) {
                return true;
            }
        }
        return false;
    }
}