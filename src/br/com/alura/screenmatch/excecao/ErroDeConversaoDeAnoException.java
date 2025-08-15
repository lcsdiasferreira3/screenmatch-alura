package br.com.alura.screenmatch.excecao;

public class ErroDeConversaoDeAnoException extends RuntimeException { //Throwable poderia ser essa palavra no extends, mas mudamos pois o throw seria obrigatório, logo é obrigatorio fazer um try catch. com o rumtime, não é necessário o proprio java lança
    private String mensagem;

    public ErroDeConversaoDeAnoException(String mensagem) {
        this.mensagem = mensagem;
    }

    @Override
    public String getMessage() {
        return this.mensagem;
    }
}
