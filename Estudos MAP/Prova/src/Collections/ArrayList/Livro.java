package Collections.ArrayList;

public class Livro {
    private int snb;
    private String titulo;

    public Livro(int snb, String titulo){
        this.snb = snb;
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getSnb() {
        return snb;
    }
}
