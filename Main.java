//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Animal animal1 = new Cachorro("Bob", 3, 15, "Bulldog");
        Animal animal2 = new Gato("Frajola", 5, 10, "Não conheço raça de gato");
        Animal animal3 = new Passaro("Piu Piu", 2, 1, 5);

        if(animal1 instanceof Cachorro){
            ((Cachorro) animal1).mexerOrelha();
        }
        if(animal2 instanceof Gato){
            ((Gato) animal2).escalar();
        }
        if(animal3 instanceof Passaro){
            ((Passaro) animal3).voar();
        }

        som(animal1);
        som(animal2);
        som(animal3);
    }

    public static void som(Animal animal){
        animal.som();
    }
}