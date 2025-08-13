package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.Serie;
import br.com.alura.screenmatch.modelos.Titulo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PrincipalComListas {
    public static void main(String[] args) {
        Filme meuFilme = new Filme("O podereso chefão", 1979);
        meuFilme.avalia(9);
        Filme outroFilme = new Filme("Avatar", 2023);
        outroFilme.avalia(6);
        var filmeDoPaulo = new Filme("Dogville", 2003);
        filmeDoPaulo.avalia(10);
        Serie lost = new Serie("Lost", 2000);


        List<Titulo> lista = new ArrayList<>(); //O list é uma interface do arraylist que implementa outras interfaces onde você pode por exemplo puxar um newLinkedlist(), por exemplo
        lista.add(filmeDoPaulo);
        lista.add(meuFilme);
        lista.add(outroFilme);
        lista.add(lost);

        for (Titulo item: lista) { //Foreach
            System.out.println(item.getNome());
            if (item instanceof Filme filme && filme.getClassificacao() > 2) {
                System.out.println("Classsificação " + filme.getClassificacao()); //Não preciso fazer o código comentado abaixo, pois criei um if com istanceof que indentifica se é um filme ou serie e já criei a variavel 'filme', ali do lado, onde consigo puxar em baixo

               // Filme filme = (Filme) /* --> Castim do objeto item */ item;
                // System.out.println("Classsificação " + ((Filme) item).getClassificacao()); //Estou dizendo ao java que o item, não é titulo, mas filme, por isso consigo pegar o getclassificacao

            }
        }

        ArrayList<String> buscaPorArtista = new ArrayList<>();
        buscaPorArtista.add("Adam Sandler");
        buscaPorArtista.add("Paulo");
        buscaPorArtista.add("Jaqueline");
        System.out.println(buscaPorArtista);

        Collections.sort(buscaPorArtista);
        System.out.println("Depois da ordenação");
        System.out.println(buscaPorArtista);

        System.out.println("Lista de titulos ordenados");
        Collections.sort(lista);
        System.out.println(lista);

        lista.sort(Comparator.comparing(Titulo::getAnoDelancamento));
        System.out.println("Ordenando por ano");
        System.out.println(lista);
    }
}
