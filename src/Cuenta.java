public class Cuenta {
    protected double saldo;
    //constructor
    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
    }
    //getter y setter
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double monto){
        if(monto>0){
            this.saldo += monto;
            System.out.println("Deposito listo. Su saldo es de: " + this.saldo);
        }else{
            System.out.println("El monto a depositar debe ser mayor a 0.");
        }
    }
    public void retirar(double monto){
        if(monto>0 && (this.saldo-monto)>=0){
            this.saldo -= monto;
            System.out.println("Retiro existoso. Su saldo actual es de: " + saldo);
        }else{
            System.out.println("Fondos insuficientes para retirar");
        }
    }
    @Override
    public String toString() {
        return "Cuenta Bancaria Saldo Disponible: $" + this.saldo;
    }
}
