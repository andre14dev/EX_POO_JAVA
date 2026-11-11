package aula_51.B_metodo.test;

import aula_51.B_metodo.dominio.Estudante;
import aula_51.B_metodo.dominio.Sexo;
import java.util.Scanner;


public class Escola {
    public static void main(String[] args) throws InterruptedException{
        Estudante Aluno_01 = new Estudante();
        Estudante Aluno_02 = new Estudante();

        Scanner teclado = new Scanner(System.in);

        System.out.println("Vamos Cadastrar dois alunos: ");
        System.out.println("============================");
        System.out.println("Aluno 01:");

        System.out.println("Nome = ");
        String nome = teclado.nextLine();
        teclado.nextLine();

        System.out.println("Idade = ");
        int idade = teclado.nextInt();
        teclado.nextLine();

        Sexo sexo;
        System.out.println("Sexo( FEMININO/MASCULINO ) = ");
        String textosexo = teclado.nextLine().trim().toUpperCase();

        try{
            sexo = Sexo.valueOf(textosexo);
        } catch (IllegalArgumentException e){
            System.out.println("Sexo inválido.");
            sexo = Sexo.OUTRO;
        }

        Thread.sleep(5000);

        Aluno_01.cadastro(nome,idade,sexo);
        Aluno_01.mostrarDados();



    }
}
