package Collections.ArrayList;

import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Livro> livros;

    public Biblioteca(){
        livros = new ArrayList<>();
    }

    public void adicionar(Livro livro){
        livros.add(livro);
    }

    public void listar(){
        for (Livro livro : livros){
            System.out.println("Titulo: "+livro.getTitulo()+" | SNB: "+livro.getSnb());
        }
    }

    public void buscarSNB(int snb){
        boolean achou = false;
        for (Livro livro : livros){
            if(livro.getSnb() == snb){
                System.out.println("Livro achado, título: " + livro.getTitulo());
                achou = true;
            }
        }
        if(!achou){
            System.out.println("Livro não achado.");
        }
    }

    public void excluir(Livro livroToExclude){
        boolean achou = false;
        if(!livros.isEmpty()){
            for(Livro livro : livros){
                if(livro.equals(livroToExclude)){
                    livros.remove(livro);
                    listar();
                    achou = true;
                }
            }
        }
        if(!achou){
            System.out.println("Livro não achado");
        }
    }

}
