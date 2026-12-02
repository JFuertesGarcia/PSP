public class Cuenta {
    private Integer saldo = 0;

    public Integer getSaldo() {
        return saldo;
    }
    public synchronized void reintegrar(Integer dinero){
        if (saldo > dinero) {
            System.out.println("Saldo antiguo: " + this.saldo);
            System.out.println("Dinero retirado: " + dinero);
            this.saldo = this.saldo - dinero;
            System.out.println("Nuevo saldo: " + this.saldo);
        } else {
            System.out.println("ERROR: Saldo insuficiente");
        }
    }
    public synchronized void ingresar(Integer dinero){
        if(this.saldo + dinero <= 500) {
            System.out.println("Saldo antiguo: " + this.saldo);
            System.out.println("Dinero agregado: " + dinero);
            this.saldo = this.saldo + dinero;
            System.out.println("Nuevo saldo: " + this.saldo);
        } else { System.out.println("ERROR: Saldo se saldría del máximo (500)");}
    }
}
