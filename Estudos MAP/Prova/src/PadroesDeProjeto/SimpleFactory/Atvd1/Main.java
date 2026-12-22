package PadroesDeProjeto.SimpleFactory.Atvd1;

public class Main {
    public static void main(String[] args) {
        Bilheteria bilheteria = new Bilheteria();
        ReservaPorTelefone reservas = new ReservaPorTelefone();

        Ingresso venda = bilheteria.vender("MEIA", "Aventura no Espaco", 30.0);
        Ingresso reserva = reservas.reservar("INTEIRA", "Viagem ao Mar", 40.0);

        System.out.println(venda.calcularValor());    // 15.0
        System.out.println(reserva.calcularValor());  // 40.0
    }
}