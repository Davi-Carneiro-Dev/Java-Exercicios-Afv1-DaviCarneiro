package Aula_02.q03;

//Elabore um programa que tenha a seguinte execução: foto no slide.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double nota, soma = 0;
        int contador = 0;
        String resposta;


        System.out.println("Bem-vindo ao calculador de média do aluno!");

        do {
            System.out.println("Insira uma nota do aluno: ");
            nota = sc.nextDouble();

            soma += nota;
            contador++;

            System.out.print("Deseja inserir outra nota? (Digite 'S' para Sim ou 'N' para Não): ");
            resposta = sc.next();

        } while(resposta.equalsIgnoreCase("S"));

        double media = soma / contador;

        System.out.println("\nMédia das notas: " + media);
        System.out.println("Obrigado por usar o programa!");

        sc.close();
    }
}
