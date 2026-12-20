package Refatoração;

import java.util.ArrayList;

public class Turma {
    private ArrayList<Double> notasDaTurma = new ArrayList<>();
    private static final double MEDIA_MINIMA = 7.0;

    public boolean estaAprovada() {
        return calcularMediaTurma() >= MEDIA_MINIMA;
    }

    public double calcularMediaTurma(){
        double acumuladorDeNotas = 0;
        int tamanhoTurma = notasDaTurma.size();

        for (double nota : notasDaTurma) {
            acumuladorDeNotas += nota;
        }
        return acumuladorDeNotas / tamanhoTurma;
    }

 }
// Replace Magic Number
// Rename
// Extract Method