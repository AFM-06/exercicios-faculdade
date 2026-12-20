package PadroesDeProjeto.SimpleFactory;

public class IngressoCortesia extends Ingresso{

    public IngressoCortesia(String filme, double valorBase) {
        super(filme, valorBase);
    }

    @Override
    public double calcularValor() {
        return 0.0;
    }
}
