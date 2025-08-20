import java.util.HashMap;
import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {
        // Crear el HashMap de trabajadores y el scanner
        HashMap<String, Double> trabajadores = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        // Menú principal - llama a los métodos de la otra clase
        do {
            // Llamar al método para mostrar el menú
            DirectorioMetodos.mostrarMenu();

            // Llamar al método para obtener la opción
            opcion = DirectorioMetodos.obtenerOpcion(scanner);

            // Usar switch para llamar a los métodos correspondientes
            switch (opcion) {
                case 1:
                    // Llamar al método para agregar trabajador
                    DirectorioMetodos.agregarTrabajador(trabajadores, scanner);
                    break;

                case 2:
                    // Llamar al método para mostrar trabajadores
                    DirectorioMetodos.mostrarTrabajadores(trabajadores);
                    break;

                case 3:
                    // Llamar al método para actualizar salario
                    DirectorioMetodos.actualizarSalario(trabajadores, scanner);
                    break;

                case 4:
                    // Llamar al método para calcular promedio
                    DirectorioMetodos.calcularSalarioPromedio(trabajadores);
                    break;

                case 5:
                    System.out.println("¡Gracias por usar el directorio de trabajadores!");
                    break;

                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

        } while (opcion != 5);

        scanner.close();
    }
}