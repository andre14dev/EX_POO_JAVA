package aula_4_POO.execicio_06;

public class Kart {

    String nome;
    Motor capo;
    Piloto piloto;

    public Kart(){
        capo = new Motor();
    }

    void pular(){
        System.out.println("O caroo pulou....");
    }

    void soltarTurbo(){
        System.out.println("O Kart disparou como TURBOOOOOOO");
    }

    void fazerDrift(){
        System.out.println("O Kart fez um DRIFT absurdooo");
    }

}
