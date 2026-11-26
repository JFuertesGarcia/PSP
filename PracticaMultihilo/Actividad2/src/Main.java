//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws InterruptedException {
    Thread[] hilos = new Thread[5];

    for (int i = 0; i < hilos.length; i++) {
        hilos[i] = new Thread(new HolaMundoHilo("cadena " + (i + 1)));
        hilos[i].start();
    }

    for (Thread h : hilos) {
        h.join();
    }

    //Observo que al tener un orden en sus ids, el sleep los coordina
}
