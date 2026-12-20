package Collections.HashMap.Ex2;

public class Main {
    public static void main(String[] args) {
        Locadora locadora = new Locadora();

        Filme filme1 = new Filme("O feitiço de Aquila","001","********");
        Filme filme2 = new Filme("Nascido para matar","002","********");
        Filme filme3 = new Filme("O Labirinto do Fauno","003","********");
        Filme filme4 = new Filme("Sindicato de Ladrões","004","********");

        locadora.cadastrarFilme(filme1);
        locadora.cadastrarFilme(filme2);
        locadora.cadastrarFilme(filme3);
        locadora.cadastrarFilme(filme4);

        System.out.println(locadora.buscarFilme("002"));

    }
}
