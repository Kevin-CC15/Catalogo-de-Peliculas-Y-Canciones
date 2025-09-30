public class Pelicula {
    private static int contador = 0;
    private int id;
    private String nombre;
    private int ano;
    private double calificacion;
    private String notas;

    public Pelicula(){}

    public Pelicula(String nombre, int ano, double calificacion, String notas){
        this.id = sacarId();
        this.nombre = nombre;
        this.ano = ano;
        this.calificacion = calificacion;
        this.notas = notas;
    }

    public int sacarId(){
        contador++;
        return contador+24216894;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    @Override
    public String toString() {
        return "Pelicula{" + "id=" + id + ", nombre=" + nombre + ", ano=" + ano + ", calificacion=" + calificacion + ", notas=" + notas + '}';
    }
}
