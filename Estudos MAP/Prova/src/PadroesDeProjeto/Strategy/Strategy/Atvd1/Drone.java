package PadroesDeProjeto.Strategy.Strategy.Atvd1;

public class Drone {

    private String codigo;
    private double bateria;
    private double distanciaTotal;
    private double tempoTotal;
    private ModoDeVOO modoDeVOO;

    public Drone(String codigo, ModoDeVOO modoDeVOO) {
        this.codigo = codigo;
        bateria = 100.0;
        distanciaTotal = 0.0;
        tempoTotal = 0.0;
        this.modoDeVOO = modoDeVOO;
    }

    public void setModoDeVoo(ModoDeVOO modoDeVOO) {
        this.modoDeVOO = modoDeVOO;
    }


    public void entregar(double km) {
        double consumo = modoDeVOO.calcularConsumo(km);

        if (consumo > bateria) {
            System.out.printf("%s: bateria insuficiente para %.1f km!%n", codigo, km);
            return;
        }

        double tempo = modoDeVOO.calcularTempo(km);
        bateria -= consumo;
        distanciaTotal += km;
        tempoTotal += tempo;

        System.out.printf("%s: entrega de %.1f km em %.1f min | bateria: %.1f%%%n",
                codigo, km, tempo, bateria);
    }

    public double getBateria() {
        return bateria;
    }

    public void exibirResumo() {
        System.out.printf("%s percorreu %.1f km em %.1f min e terminou com %.1f%% de bateria.%n",
                codigo, distanciaTotal, tempoTotal, bateria);
    }
}
