package aula_43.test;

import aula_43.dominio.Carro;

import java.sql.SQLOutput;

public class CarroTest {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.modelo = "audi";
        carro1.nome = "TT";
        carro1.ano = 2018;

        carro2.modelo = "Ford";
        carro2.nome = "Mustang";
        carro2.ano = 2019;

        // associação

        carro1 = carro2;

        // ou

        carro2 = carro1;

        // mas nunca

        //carro1 = "algo diferente do objeto criado";

        System.out.println("Carro 1");
        System.out.println(carro1.nome);
        System.out.println(carro1.modelo);
        System.out.println(carro1.ano);

        System.out.println("==================");

        System.out.println("Carro 2");
        System.out.println(carro2.nome);
        System.out.println(carro2.modelo);
        System.out.println(carro2.ano);

    }

}