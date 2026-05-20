package aula_47.B_metodo.test;

import aula_47.B_metodo.dominio.Calculadora;

import java.lang.invoke.ConstantCallSite;

public class CalculadoraTest01 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        calculadora.SomaDoisNumeros(10,30);
        System.out.println();
        System.out.println("----------------------");
        calculadora.SubtraiDoisNumero();
        System.out.println();
        calculadora.multiplicaDoisNumeros(10,20.5);
        System.out.println();









        double resultado = calculadora.A_divideDoisNumero(10.1, 30.2);





        System.out.println(resultado);
    }
}
