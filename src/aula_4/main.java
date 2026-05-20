package aula_4;

import javax.sound.midi.Soundbank;
import java.util.Scanner;

public class main {
    public static void main (String[] args) {

        /*
        conta newconta = new conta();

        newconta.nomedodono = "Pedro";

        float quantia;

        System.out.println("Titular da conta: " + newconta.nomedodono);
        System.out.println("Saldo era de : " + newconta.saldo);

        newconta.saldo = 100;

        System.out.println("Novo saldo: " + newconta.saldo);/*

    */

        Zumbis zunbi = new Zumbis();
        Zumbis zunbi2  = new Zumbis();

        zunbi.nome = "joao";
        zunbi.vida = 100;


        System.out.println("zunbi tem " +  zunbi.vida);
        System.out.println("Quanto ele vai perder: ");
        Scanner entrada = new Scanner(System.in);

        double perda = entrada.nextDouble();

        zunbi.HP(perda);

        System.out.println("zunbi tem agora " +  zunbi.vida);

        zunbi.comer();
        zunbi.correr();
        zunbi.fala();
        entrada.close();

        System.out.println(zunbi2.tranferencia(zunbi,77));




    }

}