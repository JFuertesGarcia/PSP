public class Productor2 extends Thread{
    ColaImpresion colaImpresion;

    public Productor2(ColaImpresion colaImpresion) {
        this.colaImpresion = colaImpresion;
    }

    @Override
    public synchronized void run() {
        for (Integer i = 11; i <= 20; i++) {
            try {
                Documento documento = new Documento("Documento " + i, (int) (Math.random() * 100 + 1));
                colaImpresion.producirDocumento(documento);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
