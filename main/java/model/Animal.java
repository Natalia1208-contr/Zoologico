package model;

abstract public class Animal {
    private String nombre;
    private String id;
    private double peso;

    public Animal(String nombre, String id,double peso) {
        this.peso=peso;
        this.nombre = nombre;
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id=id;
    }
    public double getPeso() {return peso;}
    public void setPeso(double peso) {
        this.peso = peso;
    }

    public abstract void hacerSonido();

    public void mostrarAnimal() {
            System.out.println("Soy un " + this.getClass().getSimpleName() + ", me llamo " + nombre+" y peso "+peso+" kg");
    }
}
