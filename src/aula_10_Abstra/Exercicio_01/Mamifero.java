package aula_10_Abstra.Exercicio_01;

public abstract class Mamifero {

    protected String nome;
    protected double vida;

    public Mamifero(String nome, double vida){
        this.nome = nome;
        this.vida = vida;
    }

    public abstract void emitirsom();

    public void mostrainf(){};


}
