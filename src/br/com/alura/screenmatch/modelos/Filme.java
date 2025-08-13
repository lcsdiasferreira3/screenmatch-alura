package br.com.alura.screenmatch.modelos;

import br.com.alura.screenmatch.calculos.Classificavel;

public class Filme extends Titulo implements Classificavel {
private String diretor;

    public Filme(String nome, int anoDeLancamento) { //contrutor
        super(nome, anoDeLancamento);
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    @Override
    public int getClassificacao() { // Veio do implements
        return (int) pegaMedia() / 2;
    }

    @Override
    public String toString() { //Sobrescrevendo o método do prorpio java toString
        return "Filme: " + this.getNome() + " (" + this.getAnoDelancamento() + ")";
    }
}
