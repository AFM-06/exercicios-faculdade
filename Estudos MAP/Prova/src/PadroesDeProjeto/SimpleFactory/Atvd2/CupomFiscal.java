package PadroesDeProjeto.SimpleFactory.Atvd2;

public class CupomFiscal implements DocumentoFiscal {

    public CupomFiscal(){
        configurarImpostoEstadual();
    }
    public void configurarImpostoEstadual(){
        System.out.println("Imposto estadual configurado.");
    }
    @Override
    public void calcularTributos(double valor) {
        System.out.println("Cupom Fiscal: calculando tributos de " + valor);
    }
    @Override
    public void registrarEmBanco() {
        System.out.println("Cupom Fiscal registrado");
    }
}
