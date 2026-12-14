public class Productor extends Thread{
    private Maquina maquina;

    public Productor(Maquina maquina){
        this.maquina = maquina;
    }

    public synchronized void run(){
        try {
            maquina.Producir(new Bebida("Coca-cola",2));
            maquina.Producir(new Bebida("Sprite",2));
            maquina.Producir(new Bebida("Fanta",2));
            maquina.Producir(new Bebida("Pepsi",1));
            maquina.Producir(new Bebida("Kas",1));
            maquina.Producir(new Bebida("FuzeTea",1));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
