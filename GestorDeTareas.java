import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class GestorDeTareas {

    private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Tarea> listaTareas = new ArrayList<>();
    private static final Map<String, Tarea> mapaTareas = new HashMap<>();
    private static int acumuladorPrioridades = 0;

    public static void main(String[] args) {

        int opcion;

        do {
            mostrarMenu();
            opcion = Integer.parseInt(sc.nextLine());
            switch (opcion) {
                case 1 -> gregarTarea();
                case 2 -> listarTareas();
                case 3 -> buscarTarea();
                case 4 -> eliminarTarea();
                case 5 -> mostrarAcumulador();
                case 6 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 6);

    }

    public static void mostrarMenu() {
        System.out.println("\n=== Menu de Tareas ===");
        System.out.println("1. Agregar Tarea");
        System.out.println("2. Listar tareas");
        System.out.println("3. Buscar tarea por ID");
        System.out.println("4. Eliminar tarea");
        System.out.println("5. Mostrar acumulador de prioridades");
        System.out.println("6. Salir");
        System.out.print("Elige una opcion: ");
    }


    private static void gregarTarea() {
        System.out.print("ID de la tarea: ");
        String id = sc.nextLine();

        if (mapaTareas.containsKey(id)) {
            System.out.println("Ya existe una tarea con ese ID. No se puede agregar.");
            return;
        }

        System.out.print("Nombre de la tarea: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la prioridad de la tarea (1-5): ");
        int prioridad = Integer.parseInt(sc.nextLine());

        if (prioridad < 1 || prioridad > 5) {
            System.out.println("Prioridad inválida. Debe estar entre 1 y 5.");
            return;
        }

        Tarea nueva = new Tarea(nombre, prioridad);
        listaTareas.add(nueva);
        mapaTareas.put(id, nueva);
        acumuladorPrioridades += prioridad;

        System.out.println("Tarea agregada con exito: ");
        System.out.println("Total de prioridades acumuladas: " + acumuladorPrioridades);
    }


    public static void listarTareas() {
        if (mapaTareas.isEmpty()) {
            System.out.println("No hay tareas registradas.");
            return;
        }

        System.out.println("\n=== Tareas Registradas ===");
        for (Map.Entry<String, Tarea> entrada : mapaTareas.entrySet()) {
            System.out.println("ID: " + entrada.getKey() + " - ");
            entrada.getValue().ejecutar(); // Polimorfismo
        }
    }


    private static void buscarTarea() {
        System.out.print("Ingrese el ID de la tarea a buscar: ");
        String id = sc.nextLine();

        Tarea t = mapaTareas.get(id);
        if (t != null) {
            System.out.println("Tarea encontrada: ");
            t.ejecutar(); // Polimorfismo
        } else {
            System.out.println("No se encontró ninguna tarea con ese ID.");
        }
    }

    private static void eliminarTarea() {
        System.out.print("Ingrese el ID de la tarea a eliminar: ");
        String id = sc.nextLine();

        Tarea eliminada = mapaTareas.remove(id);
        if (eliminada != null) {
            listaTareas.remove(eliminada);
            acumuladorPrioridades -= eliminada.getPrioridad();
            System.out.println("Tarea eliminada con exito.");
            System.out.println("Total de prioridades acumuladas: " + acumuladorPrioridades);
        } else {
            System.out.println("No se encontró ninguna tarea con ese ID.");
        }
    }


    private static void mostrarAcumulador() {
        System.out.println("Total de prioridades acumuladas: " + acumuladorPrioridades);
    }


}











/*
    public static int leerOpcion(Scanner sc) {
        System.out.print("Elige una opcion: ");
        return sc.nextInt();
    }

    public static Resultado ejecutarOpcion(int opcion, Scanner sc, int totalPrioridad, Actividad ultimaTarea) {

        sc.nextLine(); // Limpiar el salto de línea después de leer con nextInt()

        switch (opcion) {
            case 1:
                Resultado agregado = agregarTarea(sc, totalPrioridad);
                if (agregado.getUltimaTarea() == null) {
                    agregado = new Resultado(agregado.getTotalPrioridad(), ultimaTarea);
                }
                return agregado;
            case 2:
                if (ultimaTarea != null) {
                    ultimaTarea.ejecutar(); // Polimorfismo
                } else {
                    System.out.println("Aun no hay tareas registradas.");
                }
                break;
            case 3:
                System.out.println("¡Hasta luego!");
                break;
            default:
                System.out.println("Opcion invalida. Intente de nuevo.");
        }

        return new Resultado(totalPrioridad, ultimaTarea);
    }

    public static Resultado agregarTarea(Scanner sc, int totalPrioridad) {
        System.out.print("Nombre de la tarea: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la prioridad de la tarea (1-5): ");
        int prioridad = sc.nextInt();
        sc.nextLine(); // Limpiar el salto de línea

        if (prioridad >= 1 && prioridad <= 5) {
            totalPrioridad += prioridad;
            Actividad nueva = new Tarea(nombre, prioridad);
            System.out.println("Tarea agregada: " + nueva.getNombre());
            System.out.println("Prioridad total acumulada: " + totalPrioridad);
            return new Resultado(totalPrioridad, nueva);
        }

        System.out.println("Prioridad inválida. Debe estar entre 1 y 5.");
        return new Resultado(totalPrioridad, null);
    }

    // Clase auxiliar para devolver múltiples valores
    public static class Resultado {
        private final int totalPrioridad;
        private final Actividad ultimaTarea;

        public Resultado(int totalPrioridad, Actividad ultimaTarea) {
            this.totalPrioridad = totalPrioridad;
            this.ultimaTarea = ultimaTarea;
        }

        public int getTotalPrioridad() {
            return totalPrioridad;
        }

        public Actividad getUltimaTarea() {
            return ultimaTarea;
        }
    }
*/
