package PadroesDeProjeto.Adapter.Atvd1;

public class Main{
    public static void main(String[] args) {
        Player player = new mp3Adapter();
        Player player1 = new wavAdapter();

        Aplicativo app = new Aplicativo(player1);

        app.iniciar("Tupac");
    }
}
