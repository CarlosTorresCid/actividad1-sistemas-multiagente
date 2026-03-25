import javax.swing.*;
import java.awt.*;

public class VentanaSimulacion extends JFrame {

    private PanelEntorno panelEntorno;

    public VentanaSimulacion(Entorno entorno) {
        setTitle("Simulación de Robots Recolectores");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        panelEntorno = new PanelEntorno(entorno);
        add(panelEntorno, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    public void actualizarEntorno(Entorno entorno) {
        panelEntorno.setEntorno(entorno);
    }
}