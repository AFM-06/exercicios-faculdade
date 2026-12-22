package PadroesDeProjeto.Adapter.Atvd2;

public class ServicoVenda {

    private ProcessadorPagamento processadorPagamento;

    public ServicoVenda(
            ProcessadorPagamento processadorPagamento) {

        this.processadorPagamento =
                processadorPagamento;
    }

    public void finalizarVenda(
            double valor,
            String numeroCartao) {

        boolean aprovado =
                processadorPagamento.pagar(
                        valor,
                        numeroCartao);

        if (aprovado) {
            System.out.println(
                    "Venda finalizada com sucesso.");
        } else {
            System.out.println(
                    "Pagamento recusado.");
        }
    }

    public void cancelarVenda(
            String codigoTransacao) {

        processadorPagamento
                .cancelarPagamento(
                        codigoTransacao);
    }
}