package Collections.HashMap.Ex1;

public class Main {
    public static void main(String[] args) {

        ControleIngresso controle = new ControleIngresso();

        String codigo_ingresso_1 = "01";
        String codigo_ingresso_2 = "02";
        String codigo_ingresso_2_copia = "02";
        String codigo_ingresso_3 = "03";
        String codigo_ingresso_4 = "04";
        String codigo_ingresso_5 = "05";

        controle.validarIngresso(codigo_ingresso_1);
        controle.validarIngresso(codigo_ingresso_2);
        controle.validarIngresso(codigo_ingresso_3);


        controle.adicionarIngresso(codigo_ingresso_1);
        controle.adicionarIngresso(codigo_ingresso_2);
        controle.adicionarIngresso(codigo_ingresso_3);
        controle.adicionarIngresso(codigo_ingresso_4);
        controle.adicionarIngresso(codigo_ingresso_5);

        controle.adicionarIngresso(codigo_ingresso_2_copia);
        controle.cancelarIngresso(codigo_ingresso_2);
        controle.adicionarIngresso(codigo_ingresso_2_copia);

    }
}
