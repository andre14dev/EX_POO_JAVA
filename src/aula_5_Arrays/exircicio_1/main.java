package aula_5_Arrays.exircicio_1;

import java.util.Scanner;


public class main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        CampoMinado jogo = new CampoMinado(2);

        System.out.println("=============== CAMPO MINADO ===============");
        System.out.println("Digite linha e coluna (0 ou 1)");

        while (!jogo.venceu()) {
            System.out.print("Linha: ");
            int linha = entrada.nextInt();

            System.out.print("Coluna: ");
            int coluna = entrada.nextInt();

            boolean explodiu = jogo.jogar(linha, coluna);

            if (explodiu) {
                System.out.println("Fim de jogo! Agora você já sabe onde tem mina.");
                break;
            }
        }

        if (jogo.venceu()) {
            System.out.println(" PARABÉNS! Você venceu!");
        }

        entrada.close();
    }
}
