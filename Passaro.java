public class Passaro extends Animal{
    private double tamanhoAsa;

    public Passaro(String nome, int idade, double peso, double tamanhoAsa) {
        super(nome, idade, peso);
        this.tamanhoAsa = tamanhoAsa;
    }

    public void som(){
        System.out.println(nome + " fez Piu Piu");
    }

    public void voar(){
        System.out.println(nome + " saiu voando");
    }
}
