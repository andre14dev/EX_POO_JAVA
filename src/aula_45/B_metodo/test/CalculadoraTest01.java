package aula_45.B_metodo.test;

import aula_45.B_metodo.dominio.Calculadora;

import java.lang.invoke.ConstantCallSite;

public class CalculadoraTest01 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        calculadora.SomaDoisNumeros(10,30);
        System.out.println();
        System.out.println("----------------------");
        calculadora.SubtraiDoisNumero();

    }
}
