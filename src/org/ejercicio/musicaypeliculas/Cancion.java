public class Cancion {
    private static int contador = 0;
    private int id;
    private String nombre;
    private String cantante;
    private double calificacion;
    private String notas;

    public Cancion(){}
    public Cancion(String nombre, String cantante, double calificacion, String notas){
        this.id = sacarId();
        this.nombre = nombre;
        this.cantante = cantante;
        this.calificacion = calificacion;
        this.notas = notas;
    }
    public int sacarId(){
        contador++;
        return contador+24216882;
    }

    public static int getContador() {
        return contador;
    }

    public static void setContador(int contador) {
        Cancion.contador = contador;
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

    public String getCantante() {
        return cantante;
    }

    public void setCantante(String cantante) {
        this.cantante = cantante;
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
        return "Cancion{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", cantante='" + cantante + '\'' +
                ", calificacion=" + calificacion +
                ", notas='" + notas + '\'' +
                '}';
    }
}
