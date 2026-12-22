package PadroesDeProjeto.Facade.Atvd2;

public class FinalizadorPedido {
    private PedidoFacade pedidoFacade = new PedidoFacade();

    public void finalizarPedido(String codigoPedido,
                                String cliente,
                                String codigoProduto,
                                int quantidade,
                                double valorProdutos,
                                String cep){
            pedidoFacade.finalizarPedido(codigoPedido,cliente,codigoProduto,quantidade,valorProdutos,cep);
    }
}