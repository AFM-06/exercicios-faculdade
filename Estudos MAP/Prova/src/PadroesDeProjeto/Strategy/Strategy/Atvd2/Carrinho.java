package PadroesDeProjeto.Strategy.Strategy.Atvd2;

public class Carrinho {

    private double total;
    private Estrategia estrategia;

    public Carrinho(Estrategia estrategia) {
        this.estrategia = estrategia;
    }

    public void setEstrategia(Estrategia estrategia) {
        this.estrategia = estrategia;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }
}