package aula_51.B_metodo.dominio;

public class Estudante {

    public int idade;
    public String nome;
    public Sexo sexo;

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
