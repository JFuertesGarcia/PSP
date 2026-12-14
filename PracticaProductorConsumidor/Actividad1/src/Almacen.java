import java.util.Queue;
import java.util.LinkedList;

public class Almacen {
    private Queue<Integer> buffer = new LinkedList<>();
    Integer capacidad = 5;

    public synchronized void producir(Integer valor) throws InterruptedException {
        while (buffer.size() >= capacidad) {
            wait();
        }
        buffer.add(valor);
        notifyAll();
        System.out.println("Produciendo: " + valor);
    }

    public synchronized Integer consumir() throws InterruptedException {
        while (buffer.isEmpty()) {
            wait();
        }
        Integer valor = buffer.poll();
        notifyAll();
        System.out.println("Consumiendo: " + valor);
        return valor;
    }
}
