package Aula_04.q03;

//Uma mercearia deseja informatizar o controle de seus produtos. O programa deve permitir:
//1. Cadastrar produto
//2. Exibir detalhes (nome, preço, quantidade)
//3. Calcular o valor total do estoque (preço × quantidade)
//4. Sair
//Classe a ser criada: Produto
//Atributos: nome, preco, quantidade
//Métodos: exibirDetalhes(), calcularValorTotal()

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Produto p = new Produto();

        int opcao;

        do {
            System.out.println("1 - Cadastrar produto \n2 - Exibir detalhes \n3 - Valor total do estoque \n4 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome do produto: ");
                    p.setNome(sc.nextLine());

                    System.out.print("Preço: ");
                    p.setPreco(sc.nextDouble());

                    System.out.print("Quantidade: ");
                    p.setQuantidade(sc.nextInt());
                    break;

                case 2:
                    p.exibirDetalhes();
                    break;

                case 3:
                    System.out.println("Valor total em estoque: "+p.calcularValorTotal());
                    break;

                case 4:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 4);

        sc.close();
    }
}
