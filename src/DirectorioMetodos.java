import java.util.Map;
import java.util.Scanner;
import java.util.HashMap;

public class DirectorioMetodos {

    public static void mostrarMenu() {
        System.out.println("\n=== DIRECTORIO DE TRABAJADORES ===");
        System.out.println("1. Agregar trabajador");
        System.out.println("2. Mostrar todos los trabajadores");
        System.out.println("3. Actualizar salario");
        System.out.println("4. Calcular salario promedio");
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

    public static void agregarTrabajador(HashMap<String, Double> trabajadores, Scanner scanner) {
        System.out.print("Ingrese el nombre del trabajador: ");
        String nombre = scanner.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("Error: El nombre no puede estar vacío.");
            return;
        }

        if (trabajadores.containsKey(nombre)) {
            System.out.println("⚠ El trabajador '" + nombre + "' ya existe.");
            return;
        }

        System.out.print("Ingrese el salario de " + nombre + ": ");
        try {
            double salario = Double.parseDouble(scanner.nextLine());

            if (salario < 0) {
                System.out.println("Error: El salario no puede ser negativo.");
                return;
            }

            // Agregar al HashMap (clave: nombre, valor: salario)
            trabajadores.put(nombre, salario);
            System.out.println("✓ Trabajador agregado correctamente.");

        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido para el salario.");
        }
    }

    public static void mostrarTrabajadores(HashMap<String, Double> trabajadores) {
        if (trabajadores.isEmpty()) {
            System.out.println("No hay trabajadores en el directorio.");
            return;
        }

        System.out.println("\n=== LISTA DE TRABAJADORES ===");
        System.out.println("Nombre\t\tSalario");
        System.out.println("----------------------------");

        // Recorrer el HashMap y mostrar cada entrada
        for (Map.Entry<String, Double> entry : trabajadores.entrySet()) {
            System.out.printf("%-15s $%,.2f%n", entry.getKey(), entry.getValue());
        }
    }


    public static void actualizarSalario(HashMap<String, Double> trabajadores, Scanner scanner) {
        if (trabajadores.isEmpty()) {
            System.out.println("No hay trabajadores para actualizar.");
            return;
        }

        System.out.print("Ingrese el nombre del trabajador a actualizar: ");
        String nombre = scanner.nextLine().trim();

        if (!trabajadores.containsKey(nombre)) {
            System.out.println("✗ El trabajador '" + nombre + "' no existe.");
            return;
        }

        System.out.print("Ingrese el nuevo salario para " + nombre + ": ");
        try {
            double nuevoSalario = Double.parseDouble(scanner.nextLine());

            if (nuevoSalario < 0) {
                System.out.println("Error: El salario no puede ser negativo.");
                return;
            }

            // Actualizar el salario en el HashMap
            double salarioAnterior = trabajadores.get(nombre);
            trabajadores.put(nombre, nuevoSalario);

            System.out.printf("✓ Salario actualizado: %s - $%,.2f → $%,.2f%n",
                    nombre, salarioAnterior, nuevoSalario);

        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido para el salario.");
        }
    }

    public static void calcularSalarioPromedio(HashMap<String, Double> trabajadores) {
        if (trabajadores.isEmpty()) {
            System.out.println("No hay trabajadores para calcular el promedio.");
            return;
        }

        double suma = 0;

        // Sumar todos los salarios
        for (double salario : trabajadores.values()) {
            suma += salario;
        }

        // Calcular el promedio
        double promedio = suma / trabajadores.size();

        System.out.printf("Salario promedio: $%,.2f%n", promedio);
        System.out.println("Número de trabajadores: " + trabajadores.size());
    }
}