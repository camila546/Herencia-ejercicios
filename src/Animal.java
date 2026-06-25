public abstract class Animal {
    protected String nombre;
    protected int edad;

    //constructor
    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    //getter y setter
    public String getNombre() {
        return nombre;
    }
    public int getEdad() {
        return edad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public abstract void hacerSonido();
    @Override
    public String toString() {
        return "Animal Nombre: " + this.nombre + "| Edad: " + this.edad;
    }
}
