import static java.lang.Thread.sleep;

public class Consumidor extends Thread{
    Almacen almacen;

    public Consumidor(Almacen almacen) {
        this.almacen = almacen;
    }
    public void run() {
        for (int i = 0; i < 10; i++) {
            try {
                almacen.consumir();
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
