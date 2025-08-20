import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Ejercicio2 {

    public static void main(String[] args) {
        // Crear el conjunto de libros y el scanner
        Set<String> libros = new HashSet<>();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        // Menú principal - llama a los métodos de la otra clase
        do {
            // Llamar al método para mostrar el menú
            Funciones2.mostrarMenu();

            // Llamar al método para obtener la opción
            opcion = Funciones2.obtenerOpcion(scanner);

            // Usar switch para llamar a los métodos correspondientes
            switch (opcion) {
                case 1:
                    // Llamar al método para agregar libro
                    Funciones2 .agregarLibro(libros, scanner);
                    break;

                case 2:
                    // Llamar al método para mostrar libros
                    Funciones2.mostrarLibros(libros);
                    break;

                case 3:
                    // Llamar al método para verificar libro
                    Funciones2.verificarLibro(libros, scanner);
                    break;

                case 4:
                    // Llamar al método para mostrar total
                    Funciones2.mostrarTotalLibros(libros);
                    break;

                case 5:
                    System.out.println("¡Gracias por usar el sistema de biblioteca!");
                    break;

                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

        } while (opcion != 5);

        scanner.close();
    }
}