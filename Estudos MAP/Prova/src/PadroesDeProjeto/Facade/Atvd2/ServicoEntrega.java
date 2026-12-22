package PadroesDeProjeto.Facade.Atvd2;

public class ServicoEntrega {

    public double calcularFrete(String cep) {

        System.out.println(
                "Calculando frete para o CEP "
                        + cep);

        return 25.0;
    }

    public void solicitarEntrega(
            String codigoPedido, String cep) {

        System.out.println(
                "Solicitando entrega do pedido "
                        + codigoPedido
                        + " para o CEP "
                        + cep);
    }
}