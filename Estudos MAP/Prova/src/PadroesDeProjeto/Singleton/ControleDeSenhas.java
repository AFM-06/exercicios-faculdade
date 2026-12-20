package PadroesDeProjeto.Singleton;

public class ControleDeSenhas {
    // 1. A única instância, guardada na própria classe
    private static final ControleDeSenhas INSTANCIA = new ControleDeSenhas();

    private int ultimaSenha;

    // 2. Construtor privado: ninguém de fora consegue dar new
    private ControleDeSenhas() {
        ultimaSenha = 0;
    }

    // 3. Todo mundo recebe a MESMA instância
    public static ControleDeSenhas getInstancia() {
        return INSTANCIA;
    }

    public int emitirSenha() {
        ultimaSenha++;
        return ultimaSenha;
    }
}