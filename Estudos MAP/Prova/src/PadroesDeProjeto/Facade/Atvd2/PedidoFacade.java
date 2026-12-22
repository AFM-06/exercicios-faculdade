package PadroesDeProjeto.Facade.Atvd2;

public class PedidoFacade {
    private ServicoEstoque estoque = new ServicoEstoque();

    private ServicoPagamento pagamento = new ServicoPagamento();

    private ServicoEntrega entrega = new ServicoEntrega();

    private ServicoFiscal fiscal = new ServicoFiscal();

    private ServicoNotificacao notificacao = new ServicoNotificacao();

    public void finalizarPedido(
            String codigoPedido,
            String cliente,
            String codigoProduto,
            int quantidade,
            double valorProdutos,
            String cep) {

        boolean disponivel =
                estoque.verificarDisponibilidade(
                        codigoProduto,
                        quantidade);

        if (!disponivel) {
            System.out.println(
                    "Pedido cancelado: produto indisponivel.");
            return;
        }

        estoque.reservarProduto(
                codigoProduto,
                quantidade);

        double valorFrete =
                entrega.calcularFrete(cep);

        double valorTotal =
                valorProdutos + valorFrete;

        boolean pagamentoAprovado =
                pagamento.processarPagamento(
                        cliente,
                        valorTotal);

        if (!pagamentoAprovado) {
            System.out.println(
                    "Pedido cancelado: pagamento recusado.");
            return;
        }

        fiscal.emitirNotaFiscal(
                codigoPedido,
                cliente,
                valorTotal);

        entrega.solicitarEntrega(
                codigoPedido,
                cep);

        notificacao.enviarConfirmacao(
                cliente,
                codigoPedido);

        System.out.println(
                "Pedido finalizado com sucesso.");
    }
}
