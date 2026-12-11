public class Tarea extends Actividad {
    private final int prioridad;

    public Tarea(String nombre, int prioridad) {
        super(nombre);
        if (prioridad < 1 || prioridad > 5) {
            throw new IllegalArgumentException("La prioridad debe estar entre 1 y 5.");
        }
        this.prioridad = prioridad;
    }

    public int getPrioridad() {
        return prioridad;
    }

    @Override
    public void ejecutar() {
        System.out.println("Ejecutando tarea: " + getNombre()
                + " con prioridad: " + prioridad);
    }
}
