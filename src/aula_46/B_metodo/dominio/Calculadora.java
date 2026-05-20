package aula_46.B_metodo.dominio;

public class Calculadora {

    public void SomaDoisNumeros(int num1, int num2){
        int num3 = num1 + num2;
        System.out.print(num1 + " + " + num2 + " = " + num3 );
    }

    public void SubtraiDoisNumero(){

        System.out.print("10 - 10");
    }

    public void multiplicaDoisNumeros(int num1, double num2){

        double num3 = num1 * num2;
        System.out.print(num3);
    }

    public double divideDoisNumero(double num1, double num2){
        return num1/num2;
    }


}
