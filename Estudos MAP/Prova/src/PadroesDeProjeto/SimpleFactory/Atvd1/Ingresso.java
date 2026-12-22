package PadroesDeProjeto.SimpleFactory.Atvd1;

public abstract class Ingresso {
    private String filme;
    private double valorBase;

    public Ingresso(String filme, double valorBase) {
        this.filme = filme;
        this.valorBase = valorBase;
    }
    public String getFilme() { return filme; }
    public double getValorBase() { return valorBase; }
    public abstract double calcularValor();
}