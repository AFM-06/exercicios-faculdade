package PadroesDeProjeto.Adapter.Atvd2;

public class Main {

    public static void main(String[] args) {

        ProcessadorPagamento pagamentoInterno =
                new PagamentoInterno();

        ServicoVenda venda1 =
                new ServicoVenda(pagamentoInterno);

        venda1.finalizarVenda(
                150.00,
                "1111-2222-3333-4444");

        FastPayGateway fastPay =
                new FastPayGateway();

        ProcessadorPagamento pagamentoFastPay =
                new FastPayAdapter(fastPay);

        ServicoVenda venda2 =
                new ServicoVenda(pagamentoFastPay);

        venda2.finalizarVenda(
                250.50,
                "5555-6666-7777-8888");

        venda2.cancelarVenda("987654");
    }
}