public class Circulo extends Figura {
    private double radio;

    //constructor
    public Circulo(double radio) {
        this.radio = radio;
    }
    //getter setter
    public double getRadio() {
        return radio;
    }
    public void setRadio(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2);
    }
    @Override
    public String toString() {
        return "Círculo Radio: " + this.radio + " | Área: " + calcularArea() + " | Perímetro: " + calcularPerimetro();
    }
}
