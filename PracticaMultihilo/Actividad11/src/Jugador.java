public class Jugador extends Thread{
    private Integer identificador;
    private Arbitro arbitro;
    private Boolean miTurno = false;
    public Jugador(Integer identi, Arbitro arbi){
        this.identificador = identi;
        this.arbitro = arbi;
        this.start();
    }
    public void concederTurno(){
        miTurno = true;
    }
    public void terminarTurno(){
        miTurno = false;
    }
    public Boolean getMiTurno(){
        return miTurno;
    }
    public Integer getIdentificador(){
        return identificador;
    }
    public void run() {
        while(!arbitro.getJuegoAcabado()) {
            if (getMiTurno()) {
                arbitro.adivinarNumero((int) (Math.random() * 10) + 1, getIdentificador());
                arbitro.avanzarTurno();
                terminarTurno();
            }
        }
    }
}
