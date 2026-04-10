package Aula_04.q03;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }

    public void setPreco(double preco) {
        if (preco > 0) {
            this.preco = preco;
        } else {
            System.out.println("Preço inválido!");
        }
    }
    public double getPreco() {
        return preco;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade;
        } else {
            System.out.println("Quantidade inválida!");
        }
    }
    public int getQuantidade() {
        return quantidade;
    }

    public void exibirDetalhes() {
        System.out.println("Nome:" +nome+"\nPreço: "+ preco+"\nQuantidade:"+quantidade);
    }

    public double calcularValorTotal() {
        return preco * quantidade;
    }
}
