package PadroesDeProjeto.SimpleFactory.Atvd2;


public class FabricaDeDocumentos {
    public static DocumentoFiscal criar(String tipoDocumento) {
        if (tipoDocumento.equalsIgnoreCase("NFE")) {
            return new NotaFiscalEletronica();
        } else if (tipoDocumento.equalsIgnoreCase("CUPOM")) {
            return new CupomFiscal();
        } else if (tipoDocumento.equalsIgnoreCase("EXPORTACAO")) {
            return new FaturaExportacao();
        }
        throw new IllegalArgumentException("Tipo de documento não suportado.");
    }
}