//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Maquina maquina = new Maquina();
    Productor productor = new Productor(maquina);
    Consumidor consumidor = new Consumidor(maquina);
    productor.start();
    consumidor.start();
}
