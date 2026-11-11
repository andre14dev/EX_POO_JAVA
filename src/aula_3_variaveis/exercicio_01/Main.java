package aula_3_variaveis.exercicio_01;

import java.util.Scanner;

public class Main {

    public static void teste(String[] args)/* main principal */ {

        System.out.println("=============LANCHES SEU ZÉ=============");
        int lanche_1 = 10;
        int lanche_2 = 4;
        int lanche_3 = 2;
        int total = lanche_1 + lanche_2 + lanche_3;
        float media = (float)total/3;


        /*
        System.out.println("O total de lanches é: " + total);
        System.out.println("A media de lanches é: " + media);
        */

        //entrada de dados


    }

    public static void main(String[] args) {
        System.out.println("Qual o numero de alunos:");
        Scanner entrada = new Scanner(System.in);

        int num_alunos = entrada.nextInt();


        switch(num_alunos){

            case 10:
                System.out.println("Sala a ser usada é a 16");

                break;

            case 20:
                System.out.println("Sala a ser usada é a 16");
                break;

            case 30:
                System.out.println("Sala a ser usada é a 22");

            default:
                System.out.println("Sala não encontrada.");


        }
        entrada.close();
    }
}
