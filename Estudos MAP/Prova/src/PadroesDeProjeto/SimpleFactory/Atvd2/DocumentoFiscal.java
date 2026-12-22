package PadroesDeProjeto.SimpleFactory.Atvd2;


public interface DocumentoFiscal {
    void calcularTributos(double valor);
    void registrarEmBanco();
}