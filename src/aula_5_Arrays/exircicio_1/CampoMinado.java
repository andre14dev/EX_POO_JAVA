package aula_5_Arrays.exircicio_1;

import java.util.Random;

class CampoMinado {
    int[][] campo;
    boolean[][] revelado;
    int totalSeguros;
    int segurosDescobertos;

    public CampoMinado(int tamanho) {
        campo = new int[tamanho][tamanho];
        revelado = new boolean[tamanho][tamanho];


        Random rand = new Random();
        int bombaLinha = rand.nextInt(tamanho);
        int bombaColuna = rand.nextInt(tamanho);
        campo[bombaLinha][bombaColuna] = 1;

        totalSeguros = (tamanho * tamanho) - 1;
        segurosDescobertos = 0;
    }



    public boolean jogar(int linha, int coluna) {
        if (linha < 0 || linha >= campo.length || coluna < 0 || coluna >= campo.length) {
            System.out.println("Posição inválida!");
            return false;
        }

        if (revelado[linha][coluna]) {
            System.out.println("Você já tentou essa posição!");
            return false;
        }

        revelado[linha][coluna] = true;

        if (campo[linha][coluna] == 1) {
            System.out.println("Você pisou em uma mina!");
            return true;
        } else {
            System.out.println("Essa posição é segura!");
            segurosDescobertos++;
            return false;
        }
    }

    public boolean venceu() {
        return segurosDescobertos == totalSeguros;
    }
}

