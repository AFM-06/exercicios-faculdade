package PadroesDeProjeto.Strategy.Strategy.Atvd1;

public class DroneEconomico implements ModoDeVOO {

    @Override
    public double calcularConsumo(double km) {
        return km * 2.5;
    }

    @Override
    public double calcularTempo(double km) {
        return km * 2.0;
    }
}
