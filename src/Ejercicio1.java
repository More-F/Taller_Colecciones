import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {

        ArrayList<String> tareas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            Funciones.mostrarMenu();
            opcion = Funciones.obtenerOpcion(scanner);
            switch (opcion) {
                case 1 -> Funciones.agregarTarea(tareas, scanner);
                case 2 -> Funciones.mostrarTareas(tareas);
                case 3 -> Funciones.completarTarea(tareas, scanner);
                case 4 -> Funciones.mostrarTotalTareas(tareas);
                case 5 -> System.out.println("¡Hasta pronto!");
                default -> System.out.println("Opción inválida. Intente nuevamente.");
            }

        } while (opcion != 5) ;
        scanner.close();
    }
}
