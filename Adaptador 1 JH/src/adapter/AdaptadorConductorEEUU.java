package adapter;

public class AdaptadorConductorEEUU implements Conductor {
    private ConductorEEUU conductorEEUU;
    public AdaptadorConductorEEUU(ConductorEEUU conductorEEUU) {
        this.conductorEEUU = conductorEEUU;
    }
    @Override
public void setVelocidadMedia(double velocidadkmh) {
        double velocidadmh = velocidadkmh/1.60934;
        conductorEEUU.setVelocidadMedia(velocidadmh);
}
@Override
    public double calcDistanciaMax() {
        double distanciam = conductorEEUU.calcDistanciaMax();
        return distanciam*1.60934;
}
}
