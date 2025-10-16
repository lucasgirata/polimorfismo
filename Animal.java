public class Animal {
    protected String nome;
    protected int idade;
    protected double peso;

    public Animal() {
        this.nome = "Animal";
        this.idade = 0;
        this.peso = 0.0;
    }

    public Animal(String nome, int idade, double peso){
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
    }

    public void comer(){
        System.out.println(nome + " comeu");
    }

    public void som(){
        System.out.println(nome + " fez som de animal");
    }
}
