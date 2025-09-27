package model;

public class Elefante extends Animal{
    public Elefante(String nombre, String id,double peso) {
        super(nombre, id, peso);
    }
    @Override
    public void hacerSonido(){
        System.out.println("Brrrrrrrr");
    }
}
