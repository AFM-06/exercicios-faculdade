package PadroesDeProjeto.Strategy.Strategy.Atvd2;

public class Estudante implements Estrategia{
    @Override
    public double calcularPreco(String tipoCliente, double total) {
        return total * 0.80;
    }
}
