package PadroesDeProjeto.Adapter.Atvd1;

public class mp3Adapter implements Player{
    BibliotecaMp3 bibliotecaMp3 = new BibliotecaMp3();
    @Override
    public void tocar(String nomeDaMusica) {
        bibliotecaMp3.reproduzirArquivo(nomeDaMusica);
    }
}
