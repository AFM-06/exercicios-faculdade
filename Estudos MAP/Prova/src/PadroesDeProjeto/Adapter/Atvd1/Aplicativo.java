package PadroesDeProjeto.Adapter.Atvd1;

public class Aplicativo {
    private Player player;

    public Aplicativo(Player player){
        this.player = player;
    }

    void iniciar(String musica) {
        player.tocar(musica); // app preso à biblioteca
    }
}
