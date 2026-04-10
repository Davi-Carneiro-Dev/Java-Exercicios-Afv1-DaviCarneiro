package Aula_01.q01;

//Faça um programa que calcule o salário de um funcionário com base no valor da hora
//trabalhada de R$ 15.00 e na quantidade de 40 horas trabalhadas e exiba o salário.

public class Main {
    public static void main(String[] args) {

        double valorHora = 15.00;
        int horasTrabalhadas = 40;

        double salario = valorHora * horasTrabalhadas;

        System.out.println("Salário do funcionário: R$ " + salario);
    }
}
