public class Empleado {
    //atributos
    protected String nombre;
    protected String apellidos;
    protected String puesto;

    //constantes
    protected int HORAS_TRABAJADAS_DIA= 8;
    protected double PAGO_HORA = 1000;

    //constructor
    public Empleado(String nombre, String apellidos, String puesto) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.puesto = puesto;
    }
    //getters setters

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getPuesto() {
        return puesto;
    }
    public void setPuestp(String puesto) {
        this.puesto = puesto;
    }
    public void trabajar(){
        System.out.println(nombre + " esta trabajando en el puesto de: " + puesto);
    }
    public double calcularSalario(){
        //4 meses y 6 dias de trabajo
        return HORAS_TRABAJADAS_DIA * PAGO_HORA * 6 * 4;
    }
    @Override
    public String toString() {
        return "Empleado Nombre: " + this.nombre + " " + this.apellidos + "| Puesto: " + this.puesto + " | Salario: $" + calcularSalario();
    }
}
