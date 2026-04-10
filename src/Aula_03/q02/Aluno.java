package Aula_03.q02;

public class Aluno {
    String nome;
    double nota1;
    double nota2;

    public double calcularmedia() {
        return (nota1+nota2)/2;
    }

    public String verificar() {
        double media = calcularmedia();

        if (media >= 70) {
            return "Aprovado";
        } else if (media < 40) {
            return "Reprovado";
        } else {
            return "Final";
        }
    }
    public void informar() {
        System.out.println("Nome: "+nome);
        System.out.println("Média: "+calcularmedia());
        System.out.println("Situação: "+verificar());
    }
}
