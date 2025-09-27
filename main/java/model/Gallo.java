package model;

public class Gallo extends Animal {
    public Gallo(String nombre, String id,double peso){
       super(nombre, id, peso);
    }
    public void hacerSonido(){
        System.out.println("Kikiriki");
    }
}
