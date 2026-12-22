package PadroesDeProjeto.Strategy.Strategy.Atvd2;

public class Comum implements Estrategia{
    @Override
    public double calcularPreco(String tipoCliente,double total) {
        return total;
    }
}
