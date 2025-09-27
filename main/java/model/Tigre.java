package model;

public class Tigre extends Animal{
    public Tigre(String nombre, String id,double peso){
        super(nombre, id,peso);
    }
    public void hacerSonido(){
        System.out.println("Grrrrrr");
    }
}
