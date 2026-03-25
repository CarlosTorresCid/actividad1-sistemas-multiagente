import jade.core.Agent;

public class CoordinadorAgent extends Agent {
    @Override
    protected void setup() {
        System.out.println("Coordinador iniciado: " + getLocalName());
    }
}