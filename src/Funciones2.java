import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Funciones2 {

    public static void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE BIBLIOTECA ===");
        System.out.println("1. Agregar libro");
        System.out.println("2. Mostrar todos los libros");
        System.out.println("3. Verificar si un libro está disponible");
        System.out.println("4. Mostrar número total de libros únicos");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción (1-5): ");
    }

    public static int obtenerOpcion(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // Retorna -1 si la entrada no es un número
        }
    }

    public static void agregarLibro(Set<String> libros, Scanner scanner) {
        System.out.print("Ingrese el título del libro: ");
        String titulo = scanner.nextLine().trim();

        if (titulo.isEmpty()) {
            System.out.println("Error: El título no puede estar vacío.");
            return;
        }

        // El add() retorna true si el elemento era nuevo, false si ya existía
        if (libros.add(titulo)) {
            System.out.println("✓ Libro agregado correctamente.");
        } else {
            System.out.println("⚠ El libro ya existe en la biblioteca.");
        }
    }

    public static void mostrarLibros(Set<String> libros) {
        if (libros.isEmpty()) {
            System.out.println("No hay libros disponibles en la biblioteca.");
            return;
        }

        System.out.println("\n=== LIBROS DISPONIBLES ===");
        int contador = 1;
        for (String libro : libros) {
            System.out.println(contador + ". " + libro);
            contador++;
        }
    }

    public static void verificarLibro(Set<String> libros, Scanner scanner) {
        if (libros.isEmpty()) {
            System.out.println("No hay libros en la biblioteca para verificar.");
            return;
        }

        System.out.print("Ingrese el título del libro a verificar: ");
        String titulo = scanner.nextLine().trim();

        if (titulo.isEmpty()) {
            System.out.println("Error: Debe ingresar un título.");
            return;
        }

        // contains() verifica si el libro existe en el conjunto
        if (libros.contains(titulo)) {
            System.out.println("✓ El libro '" + titulo + "' SÍ está disponible.");
        } else {
            System.out.println("✗ El libro '" + titulo + "' NO está disponible.");
        }
    }

    public static void mostrarTotalLibros(Set<String> libros) {
        System.out.println("Total de libros únicos: " + libros.size());
    }


}
