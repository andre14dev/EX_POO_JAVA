package aula_4_POO.execicio_06;

import java.util.Scanner;

public class main {
    public static void main (String[] args) {


    System.out.println("++++++++    VAMOS ANDAR DE KART     ++++++++");
    System.out.println("Temos 3 opçoes de kart:");
    double escolha = 0 ;
        for(int j=0;j<3;j++) {
             System.out.println("** TEMOS APENAS ESSAS ESCOLHAS CILINDRADA ** ");
             System.out.print("Kart iniciante ( 50 cilindradas )\nKart moderado ( 100 cilindradas )\nKart experiente ( 150 cilindradas )\n");
             System.out.println("Digite a cilindrada de qual vc quer ir:");
             Scanner entrada = new Scanner(System.in);
             escolha = entrada.nextDouble();

                if (escolha == 50){
                    break;

                }

                else if (escolha == 100){
                    break;
                }

                else if (escolha == 150){
                    break;}

                else {
                    System.out.println("Por favor uma das cilindradas que temos ( 50, 100 ou 150). ");
                    j = 1;
            entrada.close();
         }
    }
    System.out.println("Vamos com: " + escolha + ", então");

    Kart carro = new Kart();
    carro.piloto = new Piloto();


    carro.nome = "Gol";
    carro.capo.cilindradas = escolha;
    carro.piloto.nome = "Yasmin";
    carro.piloto.vilao = true;
    System.out.println("Olá " + carro.piloto.nome + " nossa nova piloto, você vai pilotar " + carro.nome );

    System.out.println("você está a " +  carro.capo.velocidademaxima);

    carro.pular();
    carro.fazerDrift();
    carro.soltarTurbo();

    System.out.println("você está a " +  carro.capo.velocidademaxima + "Você chegouuuu");

    }

}