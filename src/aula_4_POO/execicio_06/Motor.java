package aula_4_POO.execicio_06;
import java.util.Random;
public class Motor {
    Random rand = new Random();
    double cilindradas ;
    float velocidademaxima = rand.nextInt(150);


    void mostrainfo(){
        System.out.println("Cilindradas do Motor");
    }
}
