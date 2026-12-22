package PadroesDeProjeto.Facade.Atvd2;

public class ServicoEstoque {

    public boolean verificarDisponibilidade(
            String codigoProduto, int quantidade) {

        System.out.println(
                "Verificando disponibilidade do produto "
                        + codigoProduto);

        return true;
    }

    public void reservarProduto(
            String codigoProduto, int quantidade) {

        System.out.println(
                "Reservando " + quantidade
                        + " unidade(s) do produto "
                        + codigoProduto);
    }
}