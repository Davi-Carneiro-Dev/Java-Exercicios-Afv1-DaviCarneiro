package Aula_03.q02;

//Elabore um programa em java que informe se um aluno ele está aprovado, reprovado ou na final.
//O sistema deve solicitar o nome e as notas do aluno. Em seguida, realiza o cálculo da média e
//informa a situação acadêmica. Se a média for >= 70 está aprovado, abaixo de 40 está reprovado,
//senão, está na final.

import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        Scanner sa = new Scanner(System.in);
        Aluno a = new Aluno();

        System.out.print("Digite o seu nome: ");
        a.nome = sa.nextLine();

        System.out.print("Qual foi a sua primeira nota: ");
        a.nota1 = sc.nextDouble();

        System.out.print("Qual foi a sua segunda nota: ");
        a.nota2 = sc.nextDouble();

        a.calcularmedia();
        a.verificar();
        a.informar();

    }
}
