public class Productor1 extends Thread{
    ColaImpresion colaImpresion;

    public Productor1(ColaImpresion colaImpresion) {
        this.colaImpresion = colaImpresion;
    }

    @Override
    public synchronized void run() {
        for (Integer i = 1; i <= 10; i++) {
            try {
                Documento documento = new Documento("Documento " + i, (int) (Math.random() * 100 + 1));
                colaImpresion.producirDocumento(documento);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
