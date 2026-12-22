package PadroesDeProjeto.Facade.Atvd2;

public class ServicoFiscal {

    public void emitirNotaFiscal(
            String codigoPedido,
            String cliente,
            double valorTotal) {

        System.out.println(
                "Emitindo nota fiscal do pedido "
                        + codigoPedido
                        + " no valor de R$ "
                        + valorTotal);
    }
}