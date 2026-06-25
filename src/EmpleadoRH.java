public class EmpleadoRH extends Empleado{

    public EmpleadoRH(String nombre, String apellidos, String puesto) {
        super(nombre, apellidos, puesto);
    }

    public void contratarEmpelado(Empleado nuevoEmpleado){
        System.out.println(this.nombre + " RH ha contratado a: " + nuevoEmpleado);
    }
    @Override
    public String toString() {
        return "Empleado de RH Nombre: " + this.nombre + " " + this.apellidos + "| Puesto: " + this.puesto;
    }
}
