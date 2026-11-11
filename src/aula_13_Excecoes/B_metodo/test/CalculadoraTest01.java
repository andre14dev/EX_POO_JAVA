package aula_48.B_metodo.test;

import aula_48.B_metodo.dominio.Calculadora;
import aula_48.B_metodo.dominio.AlteraValor;

import java.lang.invoke.ConstantCallSite;

public class CalculadoraTest01 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        AlteraValor altera = new AlteraValor();
        calculadora.SomaDoisNumeros(10,30);
        System.out.println();
        System.out.println("----------------------");
        calculadora.SubtraiDoisNumero();
        System.out.println();
        calculadora.multiplicaDoisNumeros(10,20.5);
        System.out.println();


        double resultado = calculadora.A_divideDoisNumero(10.1, 30.2);


        // oq é enviado será apenas uma copia
        double novovalor = altera.Valorint(90);

        System.out.println("O valor double é " + novovalor);



        System.out.println(resultado);
    }
}
