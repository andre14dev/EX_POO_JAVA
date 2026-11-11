package aula_3_variaveis.exercicio_02;

import java.util.Random;
import java.util.Scanner;

public class exercicio_5 {

    public static void main(String[] args) {

        Random comparacao = new Random();

        int tentativas = 1;

        int x = comparacao.nextInt(10) + 1;

        boolean certo = false;

        System.out.println("Qual o valor vc acha que eu pensei ?");

        do {


            Scanner entrada_numero = new Scanner(System.in);

            int entradas = entrada_numero.nextInt();

            if(entradas !=x){
                System.out.println("valor errado ");
            }
            if(entradas ==x){
                System.out.println("Valor correto, era " + entradas + ", você precisou de " + tentativas);
                certo = true;

            }

            System.out.println("Tente novamente ?");

            tentativas ++;

        }while( !certo);



    }
}
