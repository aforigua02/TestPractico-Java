public class TareaService {
    private java.util.List<Tarea> tareas = new java.util.ArrayList<>();

    public void agregar(Tarea tarea) {
        tareas.add(tarea);
    }
    public void eliminar(int index) {
        tareas.remove(index);
    }
    public void cambiarEstado(int index) {
        tareas.get(index).setEstado("Completada");
    }
    public java.util.List<Tarea> filtrar(String estado) {
        java.util.List<Tarea> resultado = new java.util.ArrayList<>();
        for (Tarea tarea : tareas) {
            if (estado.equals("Todas") || estado.equals(tarea.getEstado())) {
                resultado.add(tarea);
            }
        }
        return resultado;
    }
}