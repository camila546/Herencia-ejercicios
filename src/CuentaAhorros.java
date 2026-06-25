public class CuentaAhorros extends Cuenta {

    public CuentaAhorros(double saldoInicial) {
       super(saldoInicial);
    }

    @Override
    public void retirar(double monto) {
        if(monto>0 && (this.saldo-monto)>=100){
            this.saldo -=  monto;
            System.out.println("Retiro exitoso de ahorros, su nuevo saldo es: " + this.saldo);
        }else{
            System.out.println("Retiro cancelado: El saldo en esta cuenta no puede ser menos de $100 ");
        }
    }
    @Override
    public String toString() {
        return "Cuenta de Ahorros Saldo Disponible: $" + this.saldo + " (Mínimo requerido: $100)";
    }
}
