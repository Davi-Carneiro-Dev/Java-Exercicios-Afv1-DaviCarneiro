package Aula_02.q01;

//Elabore um programa que solicite o nome e a idade de uma pessoa.O sistema deve utilizar
//teclado para capturar estes dados, exibir e ao final, perguntar se a pessoa usuária
//deseja repetir para fazer um novo cadastro. Para isso, use equalsIgnoreCase.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String r;

        Scanner sc = new Scanner(System.in);
        Scanner sa = new Scanner(System.in);

        do {
            System.out.println("Digite o seu nome: ");
            String nome = sa.nextLine();

            System.out.println("Digite sua Idade: ");
            int idade = sc.nextInt();

            System.out.println("Seu nome é "+nome+" e você tem "+idade+" anos.");

            System.out.println("Deseja Repetir o Cadastro ?");
            System.out.println("Se sim Digite: 1");
            System.out.println("Se não Digite: 2");
            r = sa.nextLine();

        } while(r.equalsIgnoreCase("1"));
    }
}