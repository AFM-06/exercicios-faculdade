package Collections.HashMap.Ex1;

import java.util.HashSet;

public class ControleIngresso {
    private HashSet<String> codigos;

    public ControleIngresso(){
        codigos = new HashSet<>();
    }

    public boolean validarIngresso(String codigo){
        if(!codigos.contains(codigo)){
            System.out.println("Ingresso Válido.");
            return true;
        }
        return false;
    }

    public boolean ingressoJaUsado(String codigo){
        if(codigos.contains(codigo)){
            System.out.println("Ingresso Usado.");
            return true;
        }
        return false;
    }

    public boolean cancelarIngresso(String codigo){
        if(codigos.contains(codigo)){
            codigos.remove(codigo);
            System.out.println("Codigo: "+codigo+" removido.");
            return true;
        }
        return false;
    }

    public void adicionarIngresso(String codigo){
        if(validarIngresso(codigo)){
            codigos.add(codigo);
        }else{
            System.out.println("Ingresso Inválido");
        }
    }
}
