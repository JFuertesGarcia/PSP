public class HolaMundoHilo implements Runnable{
    private String c;

    public void run() {
        long id = Thread.currentThread().threadId();
        try {
            Thread.sleep(id);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Hola mundo: " + c + ", " + id);
    }

    public HolaMundoHilo(String cad){
        this.c = cad;
    }
}
