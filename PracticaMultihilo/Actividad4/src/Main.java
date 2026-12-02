import java.io.File;

public class Main {
    public static void main(String[] args) {
        // Con argumento: java Main ficheros
        // Sin argumento: usa la carpeta "ficheros" por defecto
        String ruta = args.length > 0 ? args[0] : "ficheros";

        File carpeta = new File(ruta);
        File[] ficheros = carpeta.listFiles(File::isFile);

        if (ficheros == null) {
            System.out.println("La carpeta no existe o no es un directorio: " + carpeta.getAbsolutePath());
            return;
        }

        System.out.println("Número de ficheros: " + ficheros.length);

        for (File f : ficheros) {
            new ContadorLetras(f.getPath()).start();
        }
    }
}