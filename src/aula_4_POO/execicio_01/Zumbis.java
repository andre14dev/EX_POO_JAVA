package aula_4_POO.execicio_01;

public class Zumbis {

    double vida;
    String nome;

    double HP(double quantia) {
        vida -= quantia;
        return vida;
    }

    void correr(){
       System.out.println("O nosso zumbi corre");
    }

    void  comer(){
        System.out.println("agora está comendo");
    }

    void fala(){
        System.out.println("O zumbi grita seu nome " + nome);
    }

    double tranferencia(Zumbis zumbialvo, double quantia){
        vida  += quantia;
        zumbialvo.vida += quantia;
        return zumbialvo.vida;
    }




}