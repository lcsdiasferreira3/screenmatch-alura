public class Filme {
    String nome;
    int anoDelancamento;
    boolean incluidoNoPlano;
    private double somaDasAvaliacoes;
    private int totalDeAvaliacoes;
    int duracaoEmMinutos;


    int getTotalDeAvaliacoes(){
        return totalDeAvaliacoes;
    }

    void exibaFichaTecnica(){
        System.out.println("Nome do filme" + nome);
        System.out.println("Ano do lançamento" + anoDelancamento);

    }

    void avalia(double nota){
        somaDasAvaliacoes += nota;
        totalDeAvaliacoes ++;

    }

    double pegaMedia(){
        return somaDasAvaliacoes / totalDeAvaliacoes;
    }
}
