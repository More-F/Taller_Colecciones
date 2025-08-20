import java.util.ArrayList;
import java.util.Scanner;

public class Funciones {

    public static void main(String[] args) {
        // Crear la lista de tareas y el scanner
        ArrayList<String> tareas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        // Menú principal
        do {
            mostrarMenu();
            opcion = obtenerOpcion(scanner);

            switch (opcion) {
                case 1 -> agregarTarea(tareas, scanner);
                case 2 -> mostrarTareas(tareas);
                case 3 -> completarTarea(tareas, scanner);
                case 4 -> mostrarTotalTareas(tareas);
                case 5 -> System.out.println("¡Hasta pronto!");
                default -> System.out.println("Opción inválida. Intente nuevamente.");
            }

        } while (opcion != 5);

        scanner.close();
    }

    /**
     * Muestra el menú de opciones al usuario
     */
    public static void mostrarMenu() {
        System.out.println("\n=== GESTOR DE TAREAS ===");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Mostrar todas las tareas");
        System.out.println("3. Marcar tarea como completada");
        System.out.println("4. Mostrar número de tareas pendientes");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción (1-5): ");
    }

    /**
     * Obtiene y valida la opción del usuario
     */
    public static int obtenerOpcion(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // Retorna -1 si la entrada no es un número
        }
    }

    /**
     * Agrega una nueva tarea a la lista
     */
    public static void agregarTarea(ArrayList<String> tareas, Scanner scanner) {
        System.out.print("Ingrese la nueva tarea: ");
        String tarea = scanner.nextLine();

        if (!tarea.trim().isEmpty()) {
            tareas.add(tarea);
            System.out.println("✓ Tarea agregada correctamente.");
        } else {
            System.out.println("Error: La tarea no puede estar vacía.");
        }
    }

    /**
     * Muestra todas las tareas de la lista
     */
    public static void mostrarTareas(ArrayList<String> tareas) {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
            return;
        }

        System.out.println("\n=== LISTA DE TAREAS PENDIENTES ===");
        for (int i = 0; i < tareas.size(); i++) {
            System.out.println((i + 1) + ". " + tareas.get(i));
        }
    }

    /**
     * Marca una tarea como completada (la elimina de la lista)
     */
    public static void completarTarea(ArrayList<String> tareas, Scanner scanner) {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas para completar.");
            return;
        }

        mostrarTareas(tareas);
        System.out.print("\nIngrese el número de la tarea completada: ");

        try {
            int numero = Integer.parseInt(scanner.nextLine());

            if (numero < 1 || numero > tareas.size()) {
                System.out.println("Error: Número de tarea inválido.");
                return;
            }

            String tareaEliminada = tareas.remove(numero - 1);
            System.out.println("✓ Tarea completada: " + tareaEliminada);

        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido.");
        }
    }

    /**
     * Muestra el número total de tareas pendientes
     */
    public static void mostrarTotalTareas(ArrayList<String> tareas) {
        System.out.println("Tareas pendientes: " + tareas.size());
    }
}
