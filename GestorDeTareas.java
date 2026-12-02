import java.util.Scanner;

public class GestorDeTareas {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalPrioridad = 0;

        System.out.println("=== Gestor de Tareas ===");
        System.out.println("1. Agregar Tarea");
        System.out.println("2. Ver Tareas (Pendientes)");
        System.out.println("3. Salir");

        System.out.println("Seleccione una opción: ");
        int opcion = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer

        // Validamos que este entre 1 y 3
        if (opcion >= 1 && opcion <= 3) {
            if (opcion == 1) {
                System.out.println("Nombre de la tarea");
                String nombreTarea = sc.nextLine();

                System.out.println("Prioridad de la tarea (1-5)");
                int prioridad = sc.nextInt();

                // Validamos basica con operador logico
                boolean esValida = (prioridad >= 1 && prioridad <= 5);
                System.out.println("¿Prioridad válida? " + esValida);

                // Operacion aritmetica: Suma de prioridades
                totalPrioridad += prioridad;

                System.out.println("Tarea agregada " + nombreTarea + " con prioridad " + prioridad);
                System.out.println("Total de prioridad acumulada: " + totalPrioridad);

            } else if (opcion == 2) {
                System.out.println("Funcion ver tareas aun no implementadas ");
            } else {
                System.out.println("¡Hasta luego!");
            }

        } else {
            System.out.println("Opción inválida. Por favor seleccione una opción entre 1 y 3.");
        }

        sc.close();

    }
}
