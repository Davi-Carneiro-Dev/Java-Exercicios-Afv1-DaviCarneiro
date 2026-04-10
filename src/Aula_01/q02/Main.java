package Aula_01.q02;

//Elabore um programa que verifique se uma variável é maior,menor ou igual a outra
//e exiba esta informação na tela e exiba.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor da variável a: ");
        int a = sc.nextInt();

        System.out.println("Digite o valor da variável b: ");
        int b = sc.nextInt();

        if (a > b) {
            System.out.println("A é maior que B");
        } else if (a < b) {
            System.out.println("A é menor que B");
        } else {
            System.out.println("A é igual a B");
        }
    }
}

