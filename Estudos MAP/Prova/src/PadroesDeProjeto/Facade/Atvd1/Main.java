package PadroesDeProjeto.Facade.Atvd1;
class Navegador {
    void abrirSite(String url) { System.out.println("Abrindo " + url); }
}
class Login {
    void entrar(String usuario, String senha) { System.out.println("Logado: " + usuario); }
}
class Botao {
    void clicar(String nome) { System.out.println("Clicou em " + nome); }
}
class Facade{
    Navegador navegador = new Navegador();
    Login login = new Login();
    Botao botao = new Botao();
    void executarTarefa(String url, String usuario,String senha,String nomeDoBotao){
        navegador.abrirSite(url);
        login.entrar(usuario, senha);
        botao.clicar(nomeDoBotao);
    }
}

public class Main {
    public static void main(String[] args) {
    Facade roboFacade = new Facade();
    roboFacade.executarTarefa("meusite.com","andre","1234","baixar");
    }
}
