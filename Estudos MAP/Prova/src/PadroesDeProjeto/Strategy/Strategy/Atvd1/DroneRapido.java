package PadroesDeProjeto.Strategy.Strategy.Atvd1;

public class DroneRapido implements ModoDeVOO {

    @Override
    public double calcularConsumo(double km) {
        return km * 5.0;
    }

    @Override
    public double calcularTempo(double km) {
        return km * 1.0;
    }
}
