package Aula_04.q02;

public class ContaBancaria {
    private int numeroConta;
    private String titular;
    private double saldo;

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }
    public int getNumeroConta() {
        return numeroConta;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }
    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void consultarSaldo() {
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito realizado!");
        } else {
            System.out.println("Valor inválido!");
        }
    }

    public void sacar(double valor) {
        if (saldo <= 0) {
            System.out.println("Saldo zerado! Não é possível sacar.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente!");
        } else {
            saldo -= valor;
            System.out.println("Saque realizado!");
        }
    }

    public void transferir(ContaBancaria destino, double valor) {
        if (saldo <= 0) {
            System.out.println("Saldo zerado! Não é possível transferir.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente!");
        } else {
            saldo -= valor;
            destino.saldo += valor;
            System.out.println("Transferência realizada!");
        }
    }
}
