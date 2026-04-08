import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

public class ProjAnimal {

    public static void main(String[] args) throws UnsupportedEncodingException{
        Cachorro rex = new Cachorro("Rex", 3, "Labrador", "Marrom");
        Gato mimi = new Gato("Mimi", 2, "Persa", "Branco");
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.out.println(rex.nome + " é um " + rex.raca + " " + rex.cor + " de " + rex.idade + " anos.");
        System.out.println(mimi.nome + " é uma " + mimi.raca + " " + mimi.cor + " de " + mimi.idade + " anos.");

        rex.abanarRabo();
        mimi.arranhar();

        Animal[] animais = {rex, mimi};
        for(Animal a: animais){
            a.fazerSom();
        }
    }
}
