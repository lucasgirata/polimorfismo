public class Cachorro extends Animal{
    private String raca;

    public Cachorro(String nome, int idade, double peso, String raca) {
        super(nome, idade, peso);
        this.raca = raca;
    }

    public void som(){
        System.out.println(nome + " disse Au Au");
    }

    public void mexerOrelha(){
        System.out.println(nome + " mexeu as orelhinhas");
    }
}
