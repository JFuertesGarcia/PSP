public class Consumidor extends Thread{
    private Maquina maquina;

    public Consumidor(Maquina maquina){
        this.maquina = maquina;
    }

    public synchronized void run(){
        try {
            for(int i = 0; i <= 5; i++) {
                maquina.Consumir();
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
