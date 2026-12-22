package PadroesDeProjeto.Adapter.Atvd2;

public class FastPayGateway {

    public String executarCobranca(
            String cartao,
            int valorEmCentavos) {

        System.out.println(
                "Enviando cobranca para FastPay.");

        System.out.println(
                "Cartao: " + cartao);

        System.out.println(
                "Valor em centavos: "
                        + valorEmCentavos);

        return "APROVADA";
    }

    public void estornarTransacao(
            long identificador) {

        System.out.println(
                "Estornando transacao FastPay: "
                        + identificador);
    }
}