//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    ColaImpresion colaImpresion = new ColaImpresion();
    Productor1 productor1 = new Productor1(colaImpresion);
    Productor2 productor2 = new Productor2(colaImpresion);
    Consumidor consumidor = new Consumidor(colaImpresion);
    consumidor.start();
    productor1.start();
    productor2.start();

}
