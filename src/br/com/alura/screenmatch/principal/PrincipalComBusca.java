package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.excecao.ErroDeConversaoDeAnoException;
import br.com.alura.screenmatch.modelos.Titulo;
import br.com.alura.screenmatch.modelos.TituloOmdb;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalComBusca {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner leitura = new Scanner(System.in);
        String busca = "";

        List<Titulo> titulos = new ArrayList<>();
        //Antes o código da linha abaixo estava assim: new Gson
        Gson gson = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE).setPrettyPrinting().create(); //Transforma um json em uma classe // O gsonbuilder neste caso automatiza para o entendimento dos campos que vem do json estaram com a letra inicial maiscula. Mesmo no record colocando os campos com letra minuscula ele entende

        while (!busca.equalsIgnoreCase("sair")) {
            System.out.println("Digite um filme para busca: ");
            busca = leitura.nextLine();

            if(busca.equalsIgnoreCase("sair")){
                break;
            }


            String endereco = "https://www.omdbapi.com/?t=" + busca.replace(" ", "+") + "&apikey=73a0ab52"; //API presente no gmail
            try {
                HttpClient client = HttpClient.newHttpClient(); //Buscar saber o que cada um significa!!
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(endereco))
                        .build(); //Até aqui é somente a requisição
                HttpResponse<String> response = client //response é a resposta
                        .send(request, HttpResponse.BodyHandlers.ofString());
                System.out.println(response.body());

                String json = response.body();
                System.out.println(json);


                TituloOmdb meuTituloOmdb = gson.fromJson(json, TituloOmdb.class);
                System.out.println(meuTituloOmdb);

                // try { foi para cima para ser um try em todo o código
                Titulo meuTitulo = new Titulo(meuTituloOmdb); //passando o java record no contrutor para que ele recebe os campos especificados no record
                System.out.println("Titulo já convertido");
                System.out.println(meuTitulo);

//            FileWriter escrita = new FileWriter("Filmes.txt");
//            escrita.write(meuTitulo.toString());
//            escrita.close(); Código que cria um arquivo a partir de uma informação adicionada

                titulos.add(meuTitulo);
            } catch (NumberFormatException e) {
                System.out.println("Aconteceu um erro: ");
                System.out.println(e.getMessage());
            } catch (
                    IllegalArgumentException e) { //erro baseado em testes durante a criação do código --> exception é a mãe dos erros, a partir dele você acha os outros | exception.illgeal...
                System.out.println("Algum erro de argumento na busca, verifique o endereço");
            } catch (ErroDeConversaoDeAnoException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println(titulos);

        FileWriter escrita = new FileWriter("filmes.json");
        escrita.write(gson.toJson(titulos)); //caminho inverso, de classe para json
        escrita.close();
        System.out.println("O programa finalizou corretamente!");

    }
}