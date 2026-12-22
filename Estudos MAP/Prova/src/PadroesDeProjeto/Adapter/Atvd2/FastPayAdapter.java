package PadroesDeProjeto.Adapter.Atvd2;

public class FastPayAdapter implements ProcessadorPagamento {

    private FastPayGateway fastPay;

    public FastPayAdapter(FastPayGateway fastPay) {
        this.fastPay = fastPay;
    }

    @Override
    public boolean pagar(double valor, String numeroCartao) {
        int valorEmCentavos = (int) Math.round(valor * 100);

        String status = fastPay.executarCobranca(
                numeroCartao,
                valorEmCentavos);

        return status.equals("APROVADA");
    }

    @Override
    public void cancelarPagamento(String codigoTransacao) {
        long identificador = Long.parseLong(codigoTransacao);

        fastPay.estornarTransacao(identificador);
    }
}