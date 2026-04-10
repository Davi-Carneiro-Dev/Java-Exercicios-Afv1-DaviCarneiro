package Aula_04.q01;

//O programa de uma indústria realiza a folha mensal de pagamentos de seus empregados baseando-se nas seguintes regras:
//a. Inicialmente, ler os dados de cada funcionário (matrícula, nome e salário bruto).
//b. Depois, o programa deve processar o desconto do INSS, que é 15% do salário bruto. O salário líquido é a diferença entre o salário bruto e a dedução do INSS.
//c. Por fim, exibir na tela o seu contracheque, cujo formato é dado a seguir: Classe a ser criada: Funcionário
//• Atributos: matricula, nome, salarioBruto
//• Métodos:calcularInss() , calcularSalarioLiquido() , exibirContracheque()

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            Funcionario f = new Funcionario();

            System.out.print("\nDigite a matrícula: ");
            f.setMatricula(sc.nextInt());
            sc.nextLine();

            System.out.print("Digite o nome: ");
            f.setNome(sc.nextLine());

            System.out.print("Digite o salário bruto: ");
            f.setSalarioBruto(sc.nextDouble());

            // mostrar contracheque
            f.exibirContracheque();

            System.out.print("\nDeseja cadastrar outro funcionário? (1-Sim / 0-Não): ");
            opcao = sc.nextInt();

        } while (opcao != 0);

        System.out.println("Encerrando sistema...");
        sc.close();
    }
}
