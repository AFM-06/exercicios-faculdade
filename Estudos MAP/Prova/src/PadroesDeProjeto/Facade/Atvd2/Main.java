package PadroesDeProjeto.Facade.Atvd2;

public class Main {
    public static void main(String[] args) {
        FinalizadorPedido finalizador = new FinalizadorPedido();
        finalizador.finalizarPedido("P001", "Maria", "CAM-10", 2, 100.0, "01001-000");
        //Resposta 1: Facade
        //Resposta 2: PedidoFacade
        //Resposta 3: ServicoEstoque,ServicoEntrega,ServicoFiscal,ServicoNotificacao,ServicoPagamento.
        //Resposta 4: Substituindo a lógica do cliente saber de tudo, e de a cada tipo de cliente ter que refazer tudo isso apenas para um facade.
        //Resposta 5: Porque são classes publicas.
    }
}