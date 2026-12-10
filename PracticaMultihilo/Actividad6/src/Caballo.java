public class Caballo extends Thread{
    private Integer progreso = 0;
    private Integer prioridad = 5;

    public Integer getProgreso(){
        return progreso;
    }
    public void setProgreso(Integer progreso){
        this.progreso = progreso;
    }

    public Integer getPrioridad(){
        return prioridad;
    }
    public void setPrioridad(Integer prioridad){
        this.prioridad = prioridad;
    }

    public void run(){
        while(progreso < 100){
            progreso += 1;
            setPriority(getPrioridad());
            try {
                sleep((long) (Math.random() * 250) +1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
