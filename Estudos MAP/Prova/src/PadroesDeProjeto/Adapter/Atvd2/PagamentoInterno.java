package PadroesDeProjeto.Adapter.Atvd2;

public class PagamentoInterno
        implements ProcessadorPagamento {

    @Override
    public boolean pagar(
            double valor,
            String numeroCartao) {

        System.out.println(
                "Pagamento interno processado.");

        System.out.println(
                "Valor: R$ " + valor);

        return true;
    }

    @Override
    public void cancelarPagamento(
            String codigoTransacao) {

        System.out.println(
                "Cancelando pagamento interno: "
                        + codigoTransacao);
    }
}