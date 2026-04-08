public class Cachorro extends Animal{
    public Cachorro(String nome, int idade, String raca, String cor){
        super(nome, idade, raca, cor);
    }

    public void abanarRabo(){
        System.out.print(nome + " está abananado o rabo!");
    }

    @Override
    public void fazerSom(){
        System.out.println(nome + " está latindo.");
    }
}
