package PadroesDeProjeto.SimpleFactory.Atvd2;

public class FaturaExportacao implements DocumentoFiscal{

    public FaturaExportacao(){
        aplicarInsencao();
    }

    public void aplicarInsencao(){
        System.out.println("Isenção Aplicada.");
    }

    @Override
    public void calcularTributos(double valor) {
        System.out.println("Fatura de Exportação: calculando tributos de " + valor);
    }
    @Override
    public void registrarEmBanco() {
        System.out.println("Fatura de Exportação registrada.");
    }
}
