package aplicacion;

import model.*;

public class App {
    public static void main(String[] args) {
        Zoologico zoo=new Zoologico("UQmarí");
        System.out.println("Lista de animales en el zoologico "+zoo.getNombre());
        zoo.getListaAnimales().add(new Leon("Simba", "1283",150));
        zoo.getListaAnimales().add(new Elefante("Dumbo","5830",4000));
        zoo.getListaAnimales().add(new Tigre("Sable","5837",170));
        zoo.getListaAnimales().add(new Gallo("tito","5451",3));
        zoo.getListaAnimales().add(new Gato("pelusa","9834",4,10));

        zoo.mostrarAnimales();
    }
}
