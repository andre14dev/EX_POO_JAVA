package aula_10_Abstra.Exercicio_01;

public class Lontra extends Mamifero implements Nadar{

    public Lontra(String nome, double vida){
        super(nome,vida);
    }

    @Override
    public void nadar() {
        System.out.println("Eu sei nadar");
    }

    @Override
    public void emitirsom() {

    }

    @Override
    public void mostrainf(){
        System.out.println("nome: " + nome + " | Vida: " + vida);

    }

}
