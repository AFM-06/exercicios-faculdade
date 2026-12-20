package Collections.HashMap.Ex2;

public class Filme {

    private String codigo;
    private String titulo;
    private String diretor;

    public Filme(String titulo, String codigo, String diretor) {
        this.titulo = titulo;
        this.codigo = codigo;
        this.diretor = diretor;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    @Override
    public String toString() {
        return "Filme: \n" +
                "Codigo: " + codigo +
                "| Titulo: " + titulo +
                "| Diretor: " + diretor;

    }
}
