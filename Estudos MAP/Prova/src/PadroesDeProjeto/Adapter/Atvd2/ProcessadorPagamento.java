package PadroesDeProjeto.Adapter.Atvd2;

public interface ProcessadorPagamento {

    boolean pagar(
            double valor,
            String numeroCartao);

    void cancelarPagamento(
            String codigoTransacao);
}