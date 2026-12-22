package PadroesDeProjeto.Facade.Atvd2;

public class ServicoNotificacao {

    public void enviarConfirmacao(
            String cliente,
            String codigoPedido) {

        System.out.println(
                "Enviando confirmacao do pedido "
                        + codigoPedido
                        + " para "
                        + cliente);
    }
}