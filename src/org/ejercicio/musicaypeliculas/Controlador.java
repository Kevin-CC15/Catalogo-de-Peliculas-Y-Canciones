import java.util.ArrayList;

public class Controlador {
    private ArrayList<Pelicula> peliculas;
    private ArrayList<Cancion> canciones;
    private Vista vista;

    public Controlador(Vista vista) {
        this.vista = vista;
        peliculas = new ArrayList<>();
        canciones = new ArrayList<>();
    }

    public void menuPrincipal(){
        int opcion;
        do{
            opcion = vista.menu();
            switch (opcion){
                case 1:
                    menuPelicula();
                    break;
                case 2:
                    menuCancion();
                    break;
                case 3:
                    System.out.println("Saliendo.....");
                    break;
                default:
                    System.out.println("Error");
                    break;
            }
        }while (opcion!=3);

    }

    public void menuPelicula(){
        int opcion;
        do{
            opcion = vista.menuPelicula();
            switch (opcion){
                case 1:
                    agregarPelicula();
                    break;
                case 2:
                    eliminarPelicula();
                    break;
                case 3:
                    buscarPeliculaNombre();
                    break;
                case 4:
                    listarPelicula();
                    break;
                case 5:
                    System.out.println("Saliendo.....");
                break;
                default:
                    System.out.println("Opcion invalida");
                    break;

            }

        }while(opcion!=5);

    }

    public void menuCancion(){
        int opcion;
        do{
            opcion = vista.menuCancione();
            switch (opcion){
                case 1:
                    agregarCancion();
                    break;
                case 2:
                    eliminarCancion();
                    break;
                case 3:
                    buscarCancionNombre();
                    break;
                case 4:
                    listarCancion();
                    break;
                case 5:
                    System.out.println("Saliendo.....");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;

            }

        }while(opcion!=5);

    }


    //funciones de pelicula
    public void agregarPelicula(){
        Pelicula pelicula = new Pelicula(vista.nombre(), vista.ano(), vista.calificacion(), vista.notas());
    }

    public void eliminarPelicula(){
        listarPelicula();
        peliculas.remove(vista.seleccionar()-1);
        System.out.println("Pelicula eliminada");

    }

    public void buscarPeliculaNombre(){
        System.out.println("Busqueda: ");
        String nombre = vista.nombre();
        for(Pelicula pelicula : peliculas){
            if (pelicula.getNombre().toUpperCase()==nombre.toUpperCase()){
                System.out.println("Pelicula encontrada");
                System.out.println(pelicula);
            }
        }
    }

    public void listarPelicula(){
        for(Pelicula pelicula : peliculas){
            System.out.println(pelicula.getNombre());
        }
    }



    //funciones de cancion
    public void agregarCancion(){
        Cancion cancion = new Cancion(vista.nombre(), vista.cantante(), vista.calificacion(), vista.notas());
    }

    public void eliminarCancion(){
        listarCancion();
        canciones.remove(vista.seleccionar()-1);
        System.out.println("Cancion eliminada");

    }

    public void buscarCancionNombre(){
        System.out.println("Busqueda: ");
        String nombre = vista.nombre();
        for(Cancion cancion : canciones){
            if (cancion.getNombre().toUpperCase()==nombre.toUpperCase()){
                System.out.println("Pelicula encontrada");
                System.out.println(cancion);
            }
        }
    }

    public void listarCancion(){
        for(Cancion cancion : canciones){
            System.out.println(cancion.getNombre());
        }
    }


}
