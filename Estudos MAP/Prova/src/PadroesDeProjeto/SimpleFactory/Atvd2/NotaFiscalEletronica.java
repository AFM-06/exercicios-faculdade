package PadroesDeProjeto.SimpleFactory.Atvd2;

public class NotaFiscalEletronica implements DocumentoFiscal {
    public NotaFiscalEletronica() {
        configurarImpostoNacional();   // antes ficava no serviço
    }
    private void configurarImpostoNacional() {
        System.out.println("Imposto nacional configurado");
    }
    @Override
    public void calcularTributos(double valor) {
        System.out.println("NFe: calculando tributos de " + valor);
    }
    @Override
    public void registrarEmBanco() {
        System.out.println("NFe registrada");
    }
}