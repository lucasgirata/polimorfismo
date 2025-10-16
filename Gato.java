public class Gato extends Animal{
    private String estiloPelo;


    public Gato(String nome, int idade, double peso, String estiloPelo) {
        super(nome, idade, peso);
        this.estiloPelo = estiloPelo;
    }

    public void som(){
        System.out.println(nome + " fez Miau Miau");
    }

    public void escalar(){
        System.out.println(nome + " escalou a geladeira");
    }
}
