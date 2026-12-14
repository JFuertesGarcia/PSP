import java.util.LinkedList;
import java.util.Queue;

import static java.lang.Thread.sleep;

public class Maquina {
    private Queue<Bebida> bebidas = new LinkedList<>();
    private Integer capacidad = 4;

    public synchronized void Producir(Bebida bebida) throws InterruptedException {
        while(bebidas.size() >= capacidad){
            wait();
        }
        System.out.println("Fabricada: " + bebida.getNombre());
        bebidas.add(bebida);
        notifyAll();
        sleep(500);
    }
    public synchronized Bebida Consumir() throws InterruptedException {
        while(bebidas.isEmpty()){
            wait();
        }
        Bebida bebidaSacada = bebidas.poll();
        System.out.println("Comprada: " + bebidaSacada.getNombre());
        System.out.println("Por: " + bebidaSacada.getPrecio());
        sleep(500);
        notifyAll();
        return bebidaSacada;
    }
}
