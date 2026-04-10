package Aula_03.q01;

//Elabore um programa de uma indústria realiza a folha mensal de pagamentos de seus
//empregados baseando-se nas seguintes regras:
//a. Inicialmente, ler os dados de cada funcionário (matrícula, nome e salário bruto);
//b. Depois, o programa deve processar o desconto do INSS, que é 15% do salário bruto,
//e o salário líquido é a diferença entre o salário bruto e a dedução do INSS.
//c. Por fim, exibir na tela o seu contracheque, cujo formato é dado a seguir
//• Matrícula:
//• Nome completo:
//• Salário Bruto:
//• Dedução INSS:
//• Salário Líquido:

import java.util.Scanner;

public class Main {
 public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);
     Funcionario f = new Funcionario();

     System.out.print("Digite a matrícula: ");
     f.matricula = sc.nextInt();
     sc.nextLine();

     System.out.print("Digite o nome completo: ");
     f.nome = sc.nextLine();

     System.out.print("Digite o salário bruto: ");
     f.salarioBruto = sc.nextDouble();

     f.mostrarContracheque();

     sc.close();
    }
}
