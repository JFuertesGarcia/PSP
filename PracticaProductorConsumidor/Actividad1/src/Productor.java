public class Productor extends Thread{
    Almacen almacen;

    public Productor(Almacen almacen) {
        this.almacen = almacen;
    }

    public void run() {
        for (int i = 0; i < 10; i++) {
            try {
                almacen.producir(i);
                sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
