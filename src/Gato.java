public class Gato extends Animal{
    public Gato(String nome, int idade, String raca, String cor){
        super(nome, idade, raca, cor);
    }

    public void arranhar(){
        System.out.println(nome + " está arranhando o sofá.");
    }

    @Override
    public void fazerSom(){
        System.out.println(nome + " está miando.");
    }
}
