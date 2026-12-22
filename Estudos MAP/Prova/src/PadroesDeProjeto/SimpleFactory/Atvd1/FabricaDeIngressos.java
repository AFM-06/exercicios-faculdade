package PadroesDeProjeto.SimpleFactory.Atvd1;

public class FabricaDeIngressos{
    public static Ingresso criar(String tipo, String filme, double valorBase) {
        if ("INTEIRA".equals(tipo)) {
            return new IngressoInteira(filme, valorBase);
        } else if ("MEIA".equals(tipo)) {
            return new IngressoMeia(filme, valorBase);
        } else if ("CORTESIA".equals(tipo)) {
            return new IngressoCortesia(filme, valorBase);
        }
        return null; // tipo desconhecido
    }
}