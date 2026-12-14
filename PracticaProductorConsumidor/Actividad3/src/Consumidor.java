import static java.lang.Thread.sleep;

public class Consumidor extends Thread{
    ColaImpresion colaImpresion;

    public Consumidor(ColaImpresion colaImpresion){
        this.colaImpresion = colaImpresion;
    }

    public synchronized void run(){
        for(Integer i = 0; i < 20; i++) {
            try {
                Documento documento = colaImpresion.consumirDocumento();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
