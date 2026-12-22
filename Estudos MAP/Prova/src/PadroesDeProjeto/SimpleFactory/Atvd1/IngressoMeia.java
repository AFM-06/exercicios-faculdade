package PadroesDeProjeto.SimpleFactory.Atvd1;


public class IngressoMeia extends Ingresso {
    public IngressoMeia(String filme, double valorBase) {
        super(filme, valorBase);
    }
    @Override
    public double calcularValor() {
        return getValorBase() / 2;
    }
}