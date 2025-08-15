package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.calculos.CalculadoraDeTempo;
import br.com.alura.screenmatch.calculos.FiltroRecomendacao;
import br.com.alura.screenmatch.modelos.Episodio;
import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.Serie;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        Filme meuFilme = new Filme("O podereso chefão", 1979);
       // meuFilme.setNome("O podereso chefão"); --> Não é mais necessário pois o contrutor agora está presente
//        meuFilme.setAnoDelancamento(1979);
        meuFilme.setDuracaoEmMinutos(180);
        System.out.println("Duração do filme: " + meuFilme.getDuracaoEmMinutos());

        //meuFilme.exibaFichaTecnica();
        meuFilme.avalia(8);
        meuFilme.avalia(5);
        meuFilme.avalia(10);

        System.out.println("Total de avaliaçoes: " + meuFilme.getTotalDeAvaliacoes());

        Serie lost = new Serie("Lost", 2000);
//        lost.setNome("Lost");
//        lost.setAnoDelancamento(2000); Esses 2 sets foram retirados no contrutor
        //lost.exibaFichaTecnica();
        lost.setTemporadas(10);
        lost.setEpisodiosPorTemporada(10);
        lost.setMinutosPorEpisodio(50);
        System.out.println("Duração para maratonar Lost: " + lost.getDuracaoEmMinutos());


        Filme outroFilme = new Filme("Avatar", 2023);
        //outroFilme.setNome("Avatar");
//        outroFilme.setAnoDelancamento(2023);
        outroFilme.setDuracaoEmMinutos(200);

        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();
        calculadora.inclui(meuFilme);
        calculadora.inclui(outroFilme);
        calculadora.inclui(lost); //Polimorfismo
        System.out.println(calculadora.getTempoTotal());

        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.filtra(meuFilme);

        Episodio episodio = new Episodio();
        episodio.setNumero(1);
        episodio.setSerie(lost);
        episodio.setTotalVizualizacoes(300);
        filtro.filtra(episodio);

        var filmeDoPaulo = new Filme("Dogville", 2003); //O java sabe que o 'filmedopaulo' é uma instância, mesmo se eu coloco 'var'
        filmeDoPaulo.setDuracaoEmMinutos(200);
        //filmeDoPaulo.setNome("Dgoville"); --> Não é mais necessário pois o contrutor agora está presente
//      filmeDoPaulo.setAnoDelancamento(2003);
        filmeDoPaulo.avalia(10);


        ArrayList<Filme> listaDeFilme = new ArrayList<>();
        listaDeFilme.add(filmeDoPaulo);
        listaDeFilme.add(meuFilme);
        listaDeFilme.add(outroFilme);
        System.out.println("Tamanho da lista" + listaDeFilme.size());
        System.out.println("Primeiro filme" + listaDeFilme.get(0).getNome());
        System.out.println(listaDeFilme); //Sem a sobreecrita do método toString, não seria possivel vizualizar o a lista de filmes dessa forma, ele mostraria o método padrão que seria um object com varios hexadecimais.
        System.out.println("ToString do filme" + listaDeFilme.get(0).toString());
        System.out.println(listaDeFilme.size());




    }
}