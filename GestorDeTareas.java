import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class GestorDeTareas {

    private static final Scanner sc = new Scanner(System.in);
    private static final Map<String, Tarea> mapaTareas = new LinkedHashMap<>();
    private static int acumuladorPrioridades = 0;

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> agregarTarea();
                case 2 -> listarTareas();
                case 3 -> buscarTarea();
                case 4 -> eliminarTarea();
                case 5 -> mostrarAcumulador();
                case 6 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 6);

        sc.close();
    }

    public static void mostrarMenu() {
        System.out.println("\n=== Menú de Tareas ===");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Listar tareas");
        System.out.println("3. Buscar tarea por ID");
        System.out.println("4. Eliminar tarea");
        System.out.println("5. Mostrar acumulador de prioridades");
        System.out.println("6. Salir");
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número entero.");
            }
        }
    }

    private static String leerTextoNoVacio(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim();

            if (!entrada.isEmpty()) {
                return entrada;
            }
            System.out.println("Error: el valor no puede estar vacío.");
        }
    }

    private static void agregarTarea() {
        String id = leerTextoNoVacio("ID de la tarea: ");

        if (mapaTareas.containsKey(id)) {
            System.out.println("Ya existe una tarea con ese ID. No se puede agregar.");
            return;
        }

        String nombre = leerTextoNoVacio("Nombre de la tarea: ");
        int prioridad = leerEntero("Ingrese la prioridad de la tarea (1-5): ");

        if (prioridad < 1 || prioridad > 5) {
            System.out.println("Prioridad inválida. Debe estar entre 1 y 5.");
            return;
        }

        Tarea nueva = new Tarea(nombre, prioridad);
        mapaTareas.put(id, nueva);
        acumuladorPrioridades += prioridad;

        System.out.println("Tarea agregada con éxito.");
        mostrarAcumulador();
    }

    public static void listarTareas() {
        if (mapaTareas.isEmpty()) {
            System.out.println("No hay tareas registradas.");
            return;
        }

        System.out.println("\n=== Tareas Registradas ===");
        mapaTareas.forEach((id, tarea) -> {
            System.out.print("ID: " + id + " - ");
            tarea.ejecutar();
        });
    }

    private static void buscarTarea() {
        String id = leerTextoNoVacio("Ingrese el ID de la tarea a buscar: ");
        Tarea tarea = mapaTareas.get(id);

        if (tarea != null) {
            System.out.println("Tarea encontrada:");
            tarea.ejecutar();
        } else {
            System.out.println("No se encontró ninguna tarea con ese ID.");
        }
    }

    private static void eliminarTarea() {
        String id = leerTextoNoVacio("Ingrese el ID de la tarea a eliminar: ");
        Tarea eliminada = mapaTareas.remove(id);

        if (eliminada != null) {
            acumuladorPrioridades -= eliminada.getPrioridad();
            System.out.println("Tarea eliminada con éxito.");
            mostrarAcumulador();
        } else {
            System.out.println("No se encontró ninguna tarea con ese ID.");
        }
    }

    private static void mostrarAcumulador() {
        System.out.println("Total de prioridades acumuladas: " + acumuladorPrioridades);
    }
}
