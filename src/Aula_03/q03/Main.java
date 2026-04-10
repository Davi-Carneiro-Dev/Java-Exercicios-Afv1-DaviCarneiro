package Aula_03.q03;

//Defina um sistema que simule uma calculadora com soma, subtração, multiplicação e divisão.
//Caso o usuário informe 1 ele vai ver a soma de dois números digitados por ele. Caso
//informe 2, vai ver a subtração, 3 divisão e 4 multiplicação. Faça o usuário poder ver
//quantas vezes ele desejar estas operações, para isso, basta digitar o número 0.

import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        Scanner sa = new Scanner(System.in);
        Calculadora c = new Calculadora();

        do {
            System.out.print("Digite a operação desejada: \n1 - soma: \n2 - subtração \n3 - divisão \n4 - multiplicação");
            c.operacao = sc.nextInt();

            if (c.operacao == 0) {
                System.out.println("Encerrando...");
                break;
            }

            System.out.print("Digite o primeiro número: ");
            c.num1 = sc.nextDouble();

            System.out.print("Digite o segundo número: ");
            c.num2 = sc.nextDouble();

            double resultado = c.verificar();
            System.out.println("Resultado: " + resultado);

        } while (true);
    }
}
