package model;

public class Leon extends Animal {
    public Leon(String nombre, String id, double peso) {
        super(nombre, id, peso);
    }
    @Override
    public void hacerSonido() {
        System.out.println("Roooaaar");
    }
}
