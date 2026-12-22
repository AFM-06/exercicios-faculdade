package PadroesDeProjeto.Strategy.Strategy.Atvd1;

public class DroneChuva implements ModoDeVOO {

    @Override
    public double calcularConsumo(double km) {
        return km * 6.0;
    }

    @Override
    public double calcularTempo(double km) {
        return km * 1.5;
    }
}