package PadroesDeProjeto.SimpleFactory.Atvd1;


public class Bilheteria {
    private double totalVendido = 0;

    public Ingresso vender(String tipo, String filme, double valorBase) {
        Ingresso ingresso = FabricaDeIngressos.criar(tipo,filme,valorBase);
        if(ingresso!=null){
            totalVendido += ingresso.calcularValor();
        }
        return ingresso;
    }
    public double getTotalVendido() {
        return totalVendido;
    }
}