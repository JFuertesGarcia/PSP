//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Integer numeroJugadores = 5;
    Arbitro arbitro = new Arbitro((int) (Math.random()) * 10 + 1, numeroJugadores);
    for(int i = 0; i < numeroJugadores; i++)
        new Jugador(i,arbitro);
}
