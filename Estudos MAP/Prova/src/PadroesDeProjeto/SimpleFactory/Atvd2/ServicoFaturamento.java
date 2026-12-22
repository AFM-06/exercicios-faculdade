package PadroesDeProjeto.SimpleFactory.Atvd2;


public class ServicoFaturamento {

    public DocumentoFiscal processarFaturamento(String tipoDocumento, double valor) {
        DocumentoFiscal documento = FabricaDeDocumentos.criar(tipoDocumento);

        documento.calcularTributos(valor);
        documento.registrarEmBanco();

        return documento;
    }
}