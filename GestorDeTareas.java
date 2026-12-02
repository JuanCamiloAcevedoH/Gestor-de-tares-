import java.util.Scanner;

public class GestorDeTareas {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;
        int totalPrioridad = 0;

        do {
            mostrarMenu();
            opcion = leerOpcion(sc);
            totalPrioridad = ejecutarOpcion(opcion, sc, totalPrioridad);
        } while (opcion != 3);

        sc.close();

    }

    public static void mostrarMenu() {
        System.out.println("=== Gestor de Tareas ===");
        System.out.println("1. Agregar Tarea");
        System.out.println("2. Ver Tareas (Pendiente)");
        System.out.println("3. Salir");
    }

    public static int leerOpcion(Scanner sc) {
        System.out.print("Elige una opcion: ");
        return sc.nextInt();
    }

    public static int ejecutarOpcion(int opcion, Scanner sc, int totalPrioridad) {

        sc.nextLine(); // Limpiar el buffer

        switch (opcion) {
            case 1:
                totalPrioridad = agregarTarea(sc, totalPrioridad);
                break;
            case 2:
                System.out.println("Funcionalidad en desarrollo.");
                break;
            case 3:
                System.out.println("¡Hasta luego!");
                break;
            default:
                System.out.println("Opción inválida. intente de nuevo");
        }

        return totalPrioridad;
    }

    public static int agregarTarea(Scanner sc, int totalPrioridad) {
        System.out.print("Nombre de la tarea: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la prioridad de la tarea (1-5): ");
        int prioridad = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer

        if (prioridad >= 1 && prioridad <= 5) {
            totalPrioridad += prioridad;
            System.out.println("Tarea agregada: " + nombre + " con prioridad " + prioridad);
            System.out.println("Prioridad total acumulada: " + totalPrioridad);
        } else {
            System.out.println("Prioridad inválida. Debe estar entre 1 y 5.");
        }

        return totalPrioridad;
    }


}




