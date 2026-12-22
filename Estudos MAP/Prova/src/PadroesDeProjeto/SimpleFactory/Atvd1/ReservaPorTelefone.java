package PadroesDeProjeto.SimpleFactory.Atvd1;

import java.util.ArrayList;

public class ReservaPorTelefone {
    private ArrayList<Ingresso> reservas = new ArrayList<>();

    public Ingresso reservar(String tipo, String filme, double valorBase) {
        Ingresso ingresso = FabricaDeIngressos.criar(tipo,filme,valorBase);
        if(ingresso!=null){
            reservas.add(ingresso);
        }
        return ingresso;
    }

    public int getQuantidadeReservas() {
        return reservas.size();
    }
}