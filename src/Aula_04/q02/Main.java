package Aula_04.q02;

//Elabore um programa que simule um sistema bancário. Inicialmente o saldo está zerado, mas o cliente pode
//escolher qualquer uma das seguintes opções do menu:
//• Consultar saldo
//• Depositar
//• Sacar
//• Transferir
//Observações:
//• O cliente só pode sacar e transferir se o saldo da conta não estiver zerado.
//• O menu deve ser exibido quantas vezes o cliente desejar (usar repetição).
//Classe a ser criada: ContaBancaria
//• Atributos: numeroConta, titular, saldo
//• Métodos: consultarSaldo(), depositar(double valor), sacar(double valor),
//transferir(ContaBancaria destino, double valor)

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ContaBancaria conta1 = new ContaBancaria();
        ContaBancaria conta2 = new ContaBancaria();

        System.out.print("Digite o número da conta: ");
        conta1.setNumeroConta(sc.nextInt());
        sc.nextLine();

        System.out.print("Digite o titular: ");
        conta1.setTitular(sc.nextLine());

        int opcao;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Transferir");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    conta1.consultarSaldo();
                    break;

                case 2:
                    System.out.print("Valor para depósito: ");
                    double dep = sc.nextDouble();
                    conta1.depositar(dep);
                    break;

                case 3:
                    System.out.print("Valor para saque: ");
                    double saque = sc.nextDouble();
                    conta1.sacar(saque);
                    break;

                case 4:
                    System.out.print("Valor para transferir: ");
                    double valor = sc.nextDouble();
                    conta1.transferir(conta2, valor);
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
        sc.close();
    }
}
