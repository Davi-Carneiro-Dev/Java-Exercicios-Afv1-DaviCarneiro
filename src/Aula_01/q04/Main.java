package Aula_01.q04;

//Faça um programa para o cálculo de uma folha de pagamento.Para isso, o sistema deve
//saber o valor do salário. Com base na descrição abaixo, exiba o texto dos descontos
// do IR:
//• Salário até R$900,00 (inclusive) – “isento”;
//• Salário de R$901,00 até R$ 1500, 00 (inclusive) – “desconto de 5%”;
//• Salario de1501,00 até R$ 2500,00 (Inclusive) – “desconto de 10%”;
//• Salário acima de 2500 – “desconto de 20%”.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o salário: ");
        double salario = sc.nextDouble();

        double desc5 =900.00;
        double desc10 =1500.00;
        double desc20 =2500.00;

        if (salario <= desc5) {
            System.out.println("Seu salário de "+salario+" está isento de desconto.");
        } else if (salario <= desc10) {
            System.out.println("Seu salário de "+salario+" terá 5% de desconto.");
        } else if (salario <= desc20) {
            System.out.println("Seu salário de "+salario+" terá 10% de desconto.");
        } else {
            System.out.println("Seu salário de "+salario+" terá 20% de desconto.");
        }
    }
}
