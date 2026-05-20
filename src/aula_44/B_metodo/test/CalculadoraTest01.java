package aula_44.B_metodo.test;

import aula_44.B_metodo.dominio.Calculadora;

import java.lang.invoke.ConstantCallSite;

public class CalculadoraTest01 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        calculadora.SomaDoisNumeros();
        System.out.println();
        System.out.println("----------------------");
        calculadora.SubtraiDoisNumero();

    }
}
