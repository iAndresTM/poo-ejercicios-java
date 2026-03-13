package ejercicio1;

public class App {
    public static void main(String[] args) throws Exception {
        Libro libro = new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", "6767667", 1000);
        Libro libro2 = new Libro("El Principito", "Antoine de Saint-Exupery", "355565", 112);
        System.out.println(libro.toString());
        System.out.println(libro2.toString());

        if (libro.getNumeroDePaginas() > libro2.getNumeroDePaginas()) {
            System.out.println("El libro con mas paginas es: "+libro.getTitulo());
        }else{
            System.out.println("El libro con mas paginas es: "+libro2.getTitulo());
        }
    }
}
