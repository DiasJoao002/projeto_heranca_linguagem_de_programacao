public class Animal {

    protected String nome;
    protected int idade;
    protected String raca;
    protected String cor;

    public Animal(String nome, int idade, String raca, String cor){
        this.nome = nome;
        this.idade = idade;
        this.raca = raca;
        this.cor = cor;
    }

    public void fazerSom(){
        System.out.println(nome + " faz um som genérico");
    }
}
