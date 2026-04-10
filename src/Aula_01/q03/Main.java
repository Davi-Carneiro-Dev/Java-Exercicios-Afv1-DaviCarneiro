package Aula_01.q03;

//Elabore um programa que receba 3 notas (informadas pela pessoa desenvolvedora).
//Em seguida, calcule a média e verifique se o aluno está aprovado, reprovado ou
//na final.

import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Primeira nota: ");
        int nota1 = sc.nextInt();

        System.out.println("Segunda nota: ");
        int nota2 = sc.nextInt();

        System.out.println("Terceira nota: ");
        int nota3 = sc.nextInt();

        int media = (nota1 + nota2 + nota3) / 3;

        if (media >= 70) {
            System.out.println("Aprovado");
        } else if (media < 40) {
            System.out.println("Reprovado");
        } else {
            System.out.println("Recuperação");
        }
    }
}
