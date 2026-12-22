package PadroesDeProjeto.SimpleFactory.Atvd1;

public class IngressoInteira extends Ingresso {
    public IngressoInteira(String filme, double valorBase) {
        super(filme, valorBase);
    }
    @Override
    public double calcularValor() {
        return getValorBase();
    }
}