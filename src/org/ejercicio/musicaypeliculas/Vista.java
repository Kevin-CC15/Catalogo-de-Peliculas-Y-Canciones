import java.util.Scanner;

public class Vista {

    private Scanner sc;

    public int menu(){
        sc = new Scanner(System.in);
        System.out.println("Menu Aplicacion");
        System.out.println("1. Peliculas");
        System.out.println("2. Canciones");
        System.out.println("3. Salir");
        return sc.nextInt();
    }

    public int menuPelicula(){
        sc = new Scanner(System.in);
        System.out.println("""
                Menu Peliculas:
                1-Agregar Pelicula
                2-Eliminar Pelicula
                3-Buscar por nombre
                4-Listar todas las peliculas
                5-Salir
                """);
        return sc.nextInt();
    }

    public int menuCancione(){
        sc = new Scanner(System.in);
        System.out.println("""
                Menu Cancion:
                1-Agregar cancion
                2-Eliminar cancion
                3-Buscar por cancion
                4-Listar todas las cancion
                5-Salir
                """);
        return sc.nextInt();
    }

    public int seleccionar(){
        System.out.println("Seleccione una opcion");
        return sc.nextInt();
    }

    public String nombre(){
        System.out.println("Ingrese el nombre");
        return sc.next();
    }

    public String cantante(){
        System.out.println("Ingrese el cantante");
        return sc.next();
    }

    public double calificacion(){
        System.out.println("Ingrese la calificacion");
        return sc.nextDouble();
    }
    public String notas(){
        System.out.println("Ingrese las notas");
        return sc.next();
    }

    public int ano(){
        System.out.println("Ingrese el año");
        return sc.nextInt();
    }


}
