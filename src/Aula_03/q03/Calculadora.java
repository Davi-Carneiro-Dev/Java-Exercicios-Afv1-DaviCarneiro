package Aula_03.q03;

public class Calculadora {
    double num1;
    double num2;
    int operacao;

    public double soma(){
        return num1+num2;
    }

    public double sub(){
        return num1-num2;
    }

    public double div(){
        if (num2 == 0) {
            System.out.println("Não pode dividir por zero!");
            return 0;
        }
        return num1/num2;
    }

    public double multi() {
        return num1*num2;
    }

    public double verificar() {
        if (operacao == 1) {
            return soma();
        } else if (operacao == 2) {
            return sub();
        } else if (operacao == 3) {
            return div();
        } else if (operacao == 4) {
            return multi();
        } else {
            System.out.print("Opção inválida, Tente Novamente!");
            return 0;
        }
    }


}
