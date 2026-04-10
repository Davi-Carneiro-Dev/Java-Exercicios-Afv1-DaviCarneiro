package Aula_04.q01;

public class Funcionario {
    private int matricula;
    private String nome;
    private double salarioBruto;

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
    public int getMatricula() {
        return matricula;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }

    public void setSalarioBruto(double salarioBruto) {
        this.salarioBruto = salarioBruto;
    }
    public double getSalarioBruto() {
        return salarioBruto;
    }

    public double calcularInss() {
        return salarioBruto * 0.15;
    }
    public double calcularSalarioLiquido() {
        return salarioBruto - calcularInss();
    }

    public void exibirContracheque() {
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome completo: " + nome);
        System.out.println("Salário Bruto: R$ " + salarioBruto);
        System.out.println("Dedução INSS: R$ " + calcularInss());
        System.out.println("Salário Líquido: R$ " + calcularSalarioLiquido());
    }
}
