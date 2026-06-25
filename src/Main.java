//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //ejercicio 1
        Animal a = new Animal("cuqui", 5);
        a.hacerSonido();

        Gato g = new Gato("Gatis", 2, "Siames");
        g.hacerSonido();

        //ejercicio 2
        Rectangulo miRectangulo = new Rectangulo(5, 10);
        Circulo miCirculo = new Circulo(4);
        System.out.println(miRectangulo);
        System.out.println(miCirculo);

        //ejercicio 3
        Empleado emp1= new Empleado("Samanta", "Guido Morales", "Asistente veterinaria");
        emp1.trabajar();
        System.out.println("Salario mensual de " + emp1.nombre + ": $" + emp1.calcularSalario());
        //ahora el de recursos
        EmpleadoRH encargado = new EmpleadoRH("Carla", "Peres Duran", "Encargada");
        encargado.contratarEmpelado(emp1);

        //ejercicio 4
        CuentaAhorros cuentaA= new CuentaAhorros(150);
        cuentaA.retirar(30);
        cuentaA.retirar(40);

    }
}