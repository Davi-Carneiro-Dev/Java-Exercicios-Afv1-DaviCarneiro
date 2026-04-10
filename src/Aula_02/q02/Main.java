package Aula_02.q02;

//Elabore um programa de uma indústria realiza a folha mensal de pagamentos de seus
//empregados baseando-se nas seguintes regras:
//a. Inicialmente, ler os dados de cada funcionário (matrícula, nome e salário bruto);
//b. Depois, o programa deve processar o desconto do INSS, que é 15% do salário bruto, e o salário líquido é a diferença entre o salário bruto e a dedução do INSS.
//c. Por fim, exibir na tela o seu contracheque, cujo formato é dado a seguir
//• Matrícula:
//• Nome completo:
//• Salário Bruto:
//• Dedução INSS:
//• Salário Líquido:

import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        Scanner sa = new Scanner(System.in);

        System.out.print("Digite o numero da matricula: ");
        int matricula = sc.nextInt();

        System.out.print("Digite o seu nome: ");
        String nome = sa.nextLine();

        System.out.print("Digite o Valor do seu salário bruto: ");
        Double salariobruto = sc.nextDouble();

        double inss = salariobruto * 0.15;
        double salarioliquido = salariobruto - inss;

        System.out.println("Matricula: "+matricula);
        System.out.println("Nome: "+nome);
        System.out.println("Salário bruto: "+salariobruto);
        System.out.println("Dedução INSS: "+inss);
        System.out.println("Salário Líquido: "+salarioliquido);
    }
}
