package PadroesDeProjeto.Singleton;


public class Guiche {
    private String nome;
    private ControleDeSenhas controle;

    public Guiche(String nome) {
        this.nome = nome;
        controle = ControleDeSenhas.getInstancia();   // cada guichê cria o SEU contador
    }
    public String getNome() {
        return nome;
    }
    public int atender() {
        return controle.emitirSenha();
    }
}