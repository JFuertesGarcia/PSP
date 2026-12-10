public class Arbitro {
    private Integer numeroSecreto;
    private Integer turno = 1;
    private Integer numeroJugadores;
    private Boolean juegoAcabado = false;
    public Arbitro(Integer numeroJ, Integer numeroS){
        this.numeroSecreto = numeroS;
        this.numeroJugadores = numeroJ;
    }
    public Integer getTurno(){
        return turno;
    }
    public Integer getNumeroJugadores(){
        return numeroJugadores;
    }
    public synchronized void avanzarTurno(){
        this.turno += 1;
    }
    public Boolean getJuegoAcabado(){
        return juegoAcabado;
    }
    public synchronized void acabarJuego(Integer identificador){
        juegoAcabado = true;
        System.out.println("Ganador: jugador " + identificador);
        System.out.println("En el turno:" + getTurno());
        System.out.println("De " + getNumeroJugadores() + " jugadores");
    }
    public Integer getNumeroSecreto(){
        return numeroSecreto;
    }
    public void adivinarNumero(Integer numero, Integer identificador){
        System.out.println("Jugador" + identificador + "adivinando . . . " + numero);
        if (numero.equals(getNumeroSecreto())){
            acabarJuego(identificador);
        } else { System.out.println("Incorrecto!");}
    }


}
