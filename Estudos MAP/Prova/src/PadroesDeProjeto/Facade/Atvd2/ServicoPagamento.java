package PadroesDeProjeto.Facade.Atvd2;

public class ServicoPagamento {

    public boolean processarPagamento(
            String cliente, double valor) {

        System.out.println(
                "Processando pagamento de R$ "
                        + valor + " para o cliente "
                        + cliente);

        return true;
    }
}