public class Main {
    public static void main(String[] args) {
        var vista = new Vista();
        var controlador = new Controlador(vista);

        controlador.menuPrincipal();

    }
}