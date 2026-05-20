package aula_49.B_metodo.dominio;

public class Estudante {

    int idade;
    String nome;
    Sexo sexo;

    public void cadastro(String nome, int idade, Sexo sexo){
        this.idade = idade;
        this.nome = nome;
        this.sexo = sexo;

    }

    public void mostrarDados(){
        System.out.println("Dados do Aluno:");
        System.out.println("Nome : " + nome);
        System.out.println("Idade : " + idade);
        System.out.println("Sexo : " + sexo);
    }
}
