import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ContadorCaracteres {

    // Cuenta los caracteres de un fichero
    static long contar(String ruta) throws IOException {
        long total = 0;
        try (FileReader fr = new FileReader(ruta)) {
            while (fr.read() != -1) {
                total++;
            }
        }
        return total;
    }

    // Hilo que cuenta un único fichero
    static class HiloContador extends Thread {
        private final String ruta;

        public HiloContador(String ruta) {
            this.ruta = ruta;
        }

        @Override
        public void run() {
            try {
                long n = contar(ruta);
                System.out.println(ruta + ": " + n + " caracteres");
            } catch (IOException e) {
                System.out.println(ruta + ": ERROR al leer (" + e.getMessage() + ")");
            }
        }
    }

    // Versión secuencial
    static void secuencial(String[] ficheros) {
        for (String f : ficheros) {
            try {
                System.out.println(f + ": " + contar(f) + " caracteres");
            } catch (IOException e) {
                System.out.println(f + ": ERROR al leer (" + e.getMessage() + ")");
            }
        }
    }

    // Versión con un hilo por fichero
    static void concurrente(String[] ficheros) throws InterruptedException {
        List<HiloContador> hilos = new ArrayList<>();
        for (String f : ficheros) {
            HiloContador h = new HiloContador(f);
            hilos.add(h);
            h.start();
        }
        for (HiloContador h : hilos) {
            h.join(); // esperamos a que todos terminen antes de medir el tiempo
        }
    }

    public static void main(String[] args) throws InterruptedException {
        if (args.length == 0) {
            System.out.println("Uso: java ContadorCaracteres fichero1.txt fichero2.txt ...");
            return;
        }

        long t_comienzo, t_fin;

        System.out.println("--- Tarea secuencial ---");
        t_comienzo = System.currentTimeMillis();
        secuencial(args);
        t_fin = System.currentTimeMillis();
        System.out.println("El proceso ha tardado: " + (t_fin - t_comienzo) + " milisegundos");

        System.out.println("\n--- Tarea con hilos ---");
        t_comienzo = System.currentTimeMillis();
        concurrente(args);
        t_fin = System.currentTimeMillis();
        System.out.println("El proceso ha tardado: " + (t_fin - t_comienzo) + " milisegundos");
    }
}