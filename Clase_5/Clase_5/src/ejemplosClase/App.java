package ejemplosClase;
public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        // Perro miPerro = new Perro();
        // miPerro.nombre = "Firulais";
        // miPerro.raza = "Labrador";
        // miPerro.ladrar();

        // Perro otroPerro = new Perro();
        // otroPerro.nombre = "Rocky";
        // otroPerro.ladrar();

        Libro libro = new Libro();
        
        // libro.titulo = "Clean Code";
        // libro.autor = "Robert Martin";
        // libro.paginas = 464;
        // System.out.println(libro.descripcion());
        libro.setAutor("Pedro");
        System.out.println("Autor: " + libro.getAutor());
        libro.setTitulo("El principito");
        System.out.println("Titulo: " + libro.getTitulo());
        System.out.println(libro);
    
        // Producto vacio = new Producto();
        // vacio.mostrar();

        // Producto cafe = new Producto("Cafe", 12000.0);
        // cafe.mostrar();
        
    }

}
