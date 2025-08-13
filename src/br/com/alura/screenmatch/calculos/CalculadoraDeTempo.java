package br.com.alura.screenmatch.calculos;

import br.com.alura.screenmatch.modelos.Titulo;

public class CalculadoraDeTempo {
    private int tempoTotal;

    public int getTempoTotal() {
        return tempoTotal;
    }

//    public void inclui(Filme f){
//        tempoTotal += f.getDuracaoEmMinutos();
//    }

    //Sobrecarga de métodos, os dois métodos possuem nomes iguais, mas com parametros diferentes. O java consegue distinguir quando chamar o método

//    public void inclui(Serie s){
//        tempoTotal += s.getDuracaoEmMinutos();
//    }

    public void inclui(Titulo titulo){
        System.out.println("Adicionando duração em minutos de " + titulo); //Demosntra da onde está vindo o calculo
        this.tempoTotal += titulo.getDuracaoEmMinutos(); //Polimorfismo, realmente o método chamado é o titulo, o principal, mas o próprio java entende que se estou passando no parametro a série, quer dizer que vou utilizar o método getduraçãoEmminutos da série, não do filme. No fim ele utiliza o método da subclasse e não da superclasse.
    }
}
