package model;
import java.util.ArrayList;
import java.util.Optional;

public class Zoologico {
    private String nombre;
    private ArrayList<Animal> listaAnimales;

    public Zoologico(String nombre) {
        this.nombre = nombre;
        this.listaAnimales = new  ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Animal> getListaAnimales() {
        return listaAnimales;
    }

    public void setListaAnimales(ArrayList<Animal> listaAnimales) {
        this.listaAnimales = listaAnimales;
    }

    public void mostrarAnimales() {
        System.out.println("Animales en el zoológico " + nombre + ":");
        for (Animal a : listaAnimales) {
            a.mostrarAnimal();
            a.hacerSonido();
            System.out.println("------------");
        }
    }
    public String registrarAnimal(Animal nuevoAnimal) {
        String resultado = "";
        Optional<Animal> animEncontrado= buscarAnimal(nuevoAnimal.getId());
        if (animEncontrado.isEmpty()) {
            listaAnimales.add(nuevoAnimal);
            resultado = "El animal fue registrado en el zoologico";
        } else {
            resultado = "El animal ya existe previamente en el zoologico";
        }
        return resultado;
    }
    public Optional<Animal> buscarAnimal(String id){
        return listaAnimales.stream().filter(anim -> anim.getId().equals(id)).findFirst();
    }
    public String eliminarAnimal (Animal nuevoAnimal){
        String resultadoo = "";
        Optional<Animal> animEncontrado= buscarAnimal(nuevoAnimal.getId());
        if (animEncontrado.isPresent()) {
            listaAnimales.remove(nuevoAnimal);
            resultadoo = "El animal fue borrado del registro";
        } else {
            resultadoo = "El animal no existe en el registro";
        }
        return resultadoo;
    }
    public String actualizarAnimal(Animal Animal, String nombre, String id, double peso){
        String resultado = "Animal actualizado";
        Optional<Animal> animEncontrado= buscarAnimal(Animal.getId());
        if (animEncontrado.isPresent()) {
            listaAnimales.remove(Animal);
            Animal animActualizado = new Animal(nombre, id, peso) {
                @Override
                public void hacerSonido() {
                }
            };
            listaAnimales.add(animActualizado);
        } else {
            resultado = "El animal no está registrado";
        }
        return resultado;
    }
}
