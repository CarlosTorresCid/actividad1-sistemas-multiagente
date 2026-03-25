public class ObjetoRecolectable {
    private String id;
    private Posicion posicion;
    private String estado; // PENDIENTE, ASIGNADO, TRANSPORTANDO, ENTREGADO
    private String robotAsignado;

    public ObjetoRecolectable(String id, Posicion posicion) {
        this.id = id;
        this.posicion = posicion;
        this.estado = "PENDIENTE";
        this.robotAsignado = null;
    }

    public String getId() {
        return id;
    }

    public Posicion getPosicion() {
        return posicion;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getRobotAsignado() {
        return robotAsignado;
    }

    public void setRobotAsignado(String robotAsignado) {
        this.robotAsignado = robotAsignado;
    }

    @Override
    public String toString() {
        String asignacion = (robotAsignado != null) ? " -> " + robotAsignado : "";
        return id + " en " + posicion + " [" + estado + "]" + asignacion;
    }
}