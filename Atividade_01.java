import java.util.Scanner;

public class Atividade_01 {
    public static void main(String[] args) {

        //Permite a entrada de dados do usuario
        Scanner input = new Scanner(System.in);

        //Entrada (o que eu recebo do usuario)
        System.out.println("Insira a primeira nota: ");
        Double nota1 = input.nextDouble();

        System.out.println("Insira a segunda nota: ");
        Double nota2 = input.nextDouble();

        System.out.println("Insira a terceira nota: ");
        Double nota3 = input.nextDouble();

        System.out.println("Insira a quarta nota: ");
        Double nota4 = input.nextDouble();

        System.out.println("Insira a quinta nota: ");
        Double nota5 = input.nextDouble();

        System.out.println("Insira a sexta nota: ");
        Double nota6 = input.nextDouble();

        System.out.println("Insira a sétima nota: ");
        Double nota7 = input.nextDouble();

        System.out.println("Insira a oitava nota: ");
        Double nota8 = input.nextDouble();

        //Processamento(o que vamos gerar)
        Double media_primeiro_bimestre = (nota1 + nota2) / 2;
        Double media_segundo_bimestre = (nota3 + nota4) / 2;

        Double media_primeiro_semestre = (media_primeiro_bimestre + media_segundo_bimestre) / 2;

       //processamento
        Double media_teceiro_bimestre = (nota5 + nota6) / 2;
        Double media_quarto_bimestre = (nota7 + nota8) / 2;
        Double media_segundo_semestre =
                (media_teceiro_bimestre + media_quarto_bimestre) / 2;
        Double media_final = (media_primeiro_semestre + media_segundo_semestre) / 2;
        //saida
        System.out.printf("\n1' Bimestre: %.2f", media_primeiro_bimestre);
        System.out.printf("\n2' Bimestre: %.2f", media_segundo_bimestre);
        System.out.printf("\n1' Semestre: %.2f", media_primeiro_bimestre);

        //Saida
        System.out.printf("\n3' Bimestre: %.2f", media_teceiro_bimestre);
        System.out.printf("\n4' Bimestre: %.2f", media_quarto_bimestre);
        System.out.printf("\n2' Semestre: %.2f", media_segundo_bimestre);

        System.out.printf("Media Final: %2f", media_final);


        //Saida ( resultado na tela)


    }
}
