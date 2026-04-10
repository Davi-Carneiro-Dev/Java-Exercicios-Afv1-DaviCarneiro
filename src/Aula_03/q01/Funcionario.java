package Aula_03.q01;

public class Funcionario {
    int matricula;
    String nome;
    double salarioBruto;

    public double calcularINSS() {
        return salarioBruto * 0.15;
    }

    public double calcularSalarioLiquido() {
        return salarioBruto - calcularINSS();
    }

    public void mostrarContracheque() {
        System.out.println("Matrícula: "+matricula);
        System.out.println("Nome: "+nome);
        System.out.println("Salário bruto: "+salarioBruto);
        System.out.println("Dedução INSS:"+calcularINSS());
        System.out.println("Salário Líquido: "+calcularSalarioLiquido());
    }
}