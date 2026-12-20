package Collections.HashMap.Ex2;
import java.util.HashMap;

public class Locadora {
    private HashMap<String,Filme> filmes;

    public Locadora(){
        filmes = new HashMap<>();
    }

    public boolean cadastrarFilme(Filme filme){
        String codigo = filme.getCodigo();
        if(filmes.containsKey(codigo)){
            return false;
        }
        filmes.put(codigo, filme);
        return true;
    }

    public Filme buscarFilme(String codigo){
        if(filmes.containsKey(codigo)){
            return filmes.get(codigo);
        }
        return null;
    }

}
