package Collections.ArrayList;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Livro livro1 = new Livro(100,"Livro 1");
        Livro livro2 = new Livro(101,"Livro 2");
        Livro livro3 = new Livro(102,"Livro 3");
        Livro livro4 = new Livro(103,"Livro 4");

        biblioteca.adicionar(livro1);
        biblioteca.adicionar(livro2);
        biblioteca.adicionar(livro3);
        biblioteca.adicionar(livro4);

        biblioteca.listar();
        biblioteca.buscarSNB(102);
        biblioteca.excluir(livro3);

    }
}
