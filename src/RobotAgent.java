import jade.core.Agent;

public class RobotAgent extends Agent {
    @Override
    protected void setup() {
        System.out.println("Robot iniciado: " + getLocalName());
    }
}