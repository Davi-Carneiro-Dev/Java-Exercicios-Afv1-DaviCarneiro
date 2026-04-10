package Aula_04.q04;

public class Filme {
    private String nome;
    private String genero;
    private int ano;
    private int duracao;
    private double somaNotas;
    private int qtdAvaliacoes;

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public void exibirDetalhes() {
        System.out.println("Nome:"+nome+"\nGênero: "+genero+"\nAno: "+ano+"\nDuração: "+duracao+" minutos");
    }

    public void avaliar(int nota) {
        if (nota >= 0 && nota <= 10) {
            somaNotas += nota;
            qtdAvaliacoes++;
            System.out.println("Avaliação registrada!");
        } else {
            System.out.println("Nota inválida! (0 a 10)");
        }
    }

    public double calcularMediaAvaliacoes() {
        if (qtdAvaliacoes == 0) {
            return 0;
        }
        return somaNotas / qtdAvaliacoes;
    }
}
