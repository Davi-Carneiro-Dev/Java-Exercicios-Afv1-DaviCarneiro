package Aula_05.q1;

public class Main {
    public static void main(String[] args) {

        ClinicoGeral cg = new ClinicoGeral();
        cg.trabalhaNoHospital = true;
        cg.atendeEmCasa = true;

        cg.tratarPaciente();
        cg.receitar();

        System.out.println();


        Cirurgiao c = new Cirurgiao();
        c.trabalhaNoHospital = true;

        c.tratarPaciente();
        c.fazerIncisao();
    }
}