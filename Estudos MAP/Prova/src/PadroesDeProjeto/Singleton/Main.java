package PadroesDeProjeto.Singleton;

public class Main {
    public static void main(String[] args) {
        Guiche a = new Guiche("Guiche A");
        Guiche b = new Guiche("Guiche B");

        System.out.println(a.getNome() + ": " + a.atender());
        System.out.println(b.getNome() + ": " + b.atender());
        System.out.println(a.getNome() + ": " + a.atender());
    }
}