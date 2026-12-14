public class Documento {
    private String nombre;
    private Integer numeroPaginas;

    public Documento(String nombre,Integer numeroPaginas) {
        this.nombre = nombre;
        this.numeroPaginas = numeroPaginas;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getNumeroPaginas() {
        return numeroPaginas;
    }
}
