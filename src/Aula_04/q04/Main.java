package Aula_04.q04;

//Uma plataforma de streaming quer organizar seu catálogo de títulos. O programa deve permitir:
//1. Cadastrar um título.
//2. Exibir os detalhes do título (nome, gênero, ano de lançamento e duração em minutos).
//3. Avaliar o título (usuário dá uma nota de 0 a 10).
//4. Mostrar a média de avaliações.
//5. Sair
//Classe a ser criada: Filme
//• Atributos: nome, genero, ano, duracao, somaNotas, qtdAvaliacoes
//• Métodos: exibirDetalhes(), avaliar (int nota), calcularMediaAvaliacoes()

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Filme f = new Filme();

        int opcao;

        do {
            System.out.println("\n1 - Cadastrar título \n2 - Exibir detalhes \n3 - Avaliar \n4 - Média de avaliações \n5 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    f.setNome(sc.nextLine());

                    System.out.print("Gênero: ");
                    f.setGenero(sc.nextLine());

                    System.out.print("Ano: ");
                    f.setAno(sc.nextInt());

                    System.out.print("Duração (min): ");
                    f.setDuracao(sc.nextInt());
                    break;
                case 2:
                    f.exibirDetalhes();
                    break;
                case 3:
                    System.out.print("Nota (0 a 10): ");
                    int nota = sc.nextInt();
                    f.avaliar(nota);
                    break;
                case 4:
                    System.out.println("Média: " + f.calcularMediaAvaliacoes());
                    break;
                case 5:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 5);
        sc.close();
    }
}
