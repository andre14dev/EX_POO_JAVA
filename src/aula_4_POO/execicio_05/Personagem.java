package aula_4_POO.execicio_05;

public class Personagem {

    String nome;
    int pontos;
    Arma espada;


    public void Usararma(String nome, int poder, int resistencia, String descricao) {

        System.out.println("Usando arma " + nome + " com uma resistencia de " + resistencia + " e com ela você consegue; " + descricao );
    }

    public void tomardano(int dano){
        pontos =- dano;
        System.out.println("agora você tem " + pontos + " de vida.");

    }

}
