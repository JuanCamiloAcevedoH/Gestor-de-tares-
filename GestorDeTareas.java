import java.util.Scanner;

public class GestorDeTareas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        int totalPrioridad = 0;
        Actividad ultimaTarea = null;

        do {
            mostrarMenu();
            opcion = leerOpcion(sc);
            Resultado resultado = ejecutarOpcion(opcion, sc, totalPrioridad, ultimaTarea);
            totalPrioridad = resultado.getTotalPrioridad();
            ultimaTarea = resultado.getUltimaTarea();
        } while (opcion != 3);

        sc.close();
    }

    public static void mostrarMenu() {
        System.out.println("=== Gestor de Tareas ===");
        System.out.println("1. Agregar Tarea");
        System.out.println("2. Ver ultima tarea");
        System.out.println("3. Salir");
    }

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
}
