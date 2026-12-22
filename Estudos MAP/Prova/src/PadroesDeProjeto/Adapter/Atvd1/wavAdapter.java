package PadroesDeProjeto.Adapter.Atvd1;

public class wavAdapter implements Player{
    BibliotecaWav bibliotecaWav = new BibliotecaWav();
    @Override
    public void tocar(String nomeDaMusica) {
        bibliotecaWav.executar(nomeDaMusica,50);
    }
}
