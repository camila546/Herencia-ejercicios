public class Rectangulo extends Figura {
    private double base;
    private double altura;

    //constructor
    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }
    //getters setters
    public double getBase() {
        return base;
    }
    public double getAltura() {
        return altura;
    }
    public void setBase(double base) {
        this.base = base;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base*altura;
    }
    @Override
    public double calcularPerimetro() {
       return 2*(base+altura);
    }
    @Override
    public String toString() {
        return "Rectangulo Base: " + this.base + "| Altura: " + this.altura + " | Área: " + calcularArea() + " | Perímetro: " + calcularPerimetro();
    }
}
