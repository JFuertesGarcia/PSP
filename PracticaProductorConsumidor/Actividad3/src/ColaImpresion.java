import java.util.LinkedList;
import java.util.Queue;

import static java.lang.Thread.sleep;

public class ColaImpresion {
    private Queue<Documento> cola = new LinkedList<>();
    private Integer capacidad = 10;

    public synchronized void producirDocumento(Documento documento) throws InterruptedException{
        while (cola.size() >= capacidad) {
            wait();
        }
        cola.add(documento);
        System.out.println("Documento agregado a la cola: " + documento.getNombre());
        System.out.println("Número de páginas: " + documento.getNumeroPaginas());
        notifyAll();
        sleep(500);
    }
    public synchronized Documento consumirDocumento() throws InterruptedException{
        while (cola.isEmpty()) {
            wait();
        }
        Documento documento = cola.poll();
        System.out.println("Documento consumido de la cola: " + documento.getNombre());
        notifyAll();
        sleep(1000);
        return documento;
    }
}
