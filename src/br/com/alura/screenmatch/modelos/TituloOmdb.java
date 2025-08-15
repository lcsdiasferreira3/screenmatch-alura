package br.com.alura.screenmatch.modelos;

public record TituloOmdb(String title, String year, String runtime) { //Um record é estático, serve somente para dar um modelo a ser seguido, e assim, ele é puxado em algum lugar para definir esse modelo. Neste caso, está fazendo a serialização dos campos que vem do json que serão passados para a classe. Como o gson não consegue associar um campo titulo, por exemplo para title, utilizamos o record.
//Não tem mais nada aqui pq por baixo dos panos, ele já tá trabalhando em tudo.

}
