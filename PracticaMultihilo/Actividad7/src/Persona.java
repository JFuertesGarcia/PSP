public class Persona extends Thread{
    public static int getRandom(int min, int max) {

        int range = (max - min) + 1;
        int random = (int) ((range * Math.random()) + min);
        return random;
    }

    Cuenta cuenta = new Cuenta();

    @Override
    public void run() {
        cuenta.ingresar(getRandom(1,500));
        try {
            sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        cuenta.reintegrar(getRandom(1,500));
        try {
            sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        cuenta.ingresar(getRandom(1,500));
        try {
            sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        cuenta.reintegrar(getRandom(1,500));
    }
}
