public class Gato extends Animal {
    private String raza;

    //constructor
    public Gato(String nombre, int edad, String raza) {
        super(nombre, edad);
        this.raza = raza;
    }
    //getter y setter
    public String getRaza() {
        return raza;
    }
    public void setRaza(String raza) {
        this.raza = raza;
    }

    @Override
    public void hacerSonido() {
        super.hacerSonido();
        System.out.println("el gato hace: Miauuuuu");
    }
    @Override
    public String toString() {
        return "Gato Nombre: " + this.nombre + "| Edad: " + this.edad + "| Raza: " + this.raza;
    }
}
