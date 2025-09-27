package model;

public class Gato extends Animal{
    private int numBigotes;
    public Gato(String nombre, String id,double peso, int numBigotes){
        super(nombre, id, peso);
        this.numBigotes=numBigotes;
    }

    public int getNumBigotes() {
        return numBigotes;
    }
    public void setNumBigotes(int numBigotes) {
        this.numBigotes = numBigotes;
    }

    public void hacerSonido(){
        System.out.println("miauuuu");
    }
}
