import java.util.Scanner;

public class GestorDeTareas {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;
        int totalPrioridad = 0;

        do {
            System.out.println("=== Gestor de Tareas ===");
            System.out.println("1. Agregar Tarea");
            System.out.println("2. Ver Tareas (Pendiente)");
            System.out.println("3. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el buffer

            switch (opcion) {
                case 1:
                    System.out.println("Agregar Tarea");
                    String nombre = sc.nextLine();

                    System.out.println("Prioridad de la tarea (1-5)");
                    int prioridad = sc.nextInt();
                    sc.nextLine(); // Limpiar el buffer

                    if (prioridad >= 1 && prioridad <= 5) {
                        totalPrioridad += prioridad; // Se acomula la prioridad
                        System.out.println("Tarea " + nombre + " con prioridad " + prioridad + " agregada correctamente.");
                        System.out.println("Total de prioridad acumulada: " + totalPrioridad);
                    }else {
                        System.out.println("Prioridad inválida. Debe ser un número entre 1 y 5.");
                    }
                    break;
                case 2:
                    System.out.println("Funcionalidad aun no implementada. Por favor, seleccione otra opción.");
                    break;
                case 3:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida. intente de nuevo");
            }
        } while (opcion != 3);

        sc.close();

    }
}
