import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ContadorLetras extends Thread{
    private String ruta;

    public ContadorLetras(String ruta){
        this.ruta = ruta;
    }

    long contarLetras(){
        long total = 0;
        try (FileReader fr = new FileReader(ruta)) {
            while (fr.read() != -1) {
                total++;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return total;
    }
    void imprimirCuenta() {
        long inicio = System.currentTimeMillis();
        long cuenta = contarLetras();
        long fin = System.currentTimeMillis();

        System.out.println("Fichero " + ruta + ": " + cuenta
                + " caracteres (" + (fin - inicio) + " ms)");
    }

    public void run(){
        imprimirCuenta();
    }
}
