
import java.io.*;
import java.util.ArrayList;

public class GestorTareas {
    private ArrayList<Tarea> tareas;
    private final String ARCHIVO = "tareas.txt";

    public GestorTareas() {
        tareas = new ArrayList<>();
        cargarDesdeArchivo();
    }

    public void agregarTarea(String descripcion) {
        if (descripcion.trim().isEmpty()) {
            System.out.println("❌ La descripción no puede estar vacía.");
            return;
        }
        tareas.add(new Tarea(descripcion));
        System.out.println("✅ Tarea agregada.");
    }

    public void listarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("📭 No hay tareas.");
            return;
        }
        for (int i = 0; i < tareas.size(); i++) {
            System.out.println((i + 1) + ". " + tareas.get(i));
        }
    }

    public void marcarCompletada(int indice) {
        if (indice < 1 || indice > tareas.size()) {
            System.out.println("❌ Índice inválido.");
            return;
        }
        tareas.get(indice - 1).marcarCompletada();
        System.out.println("✅ Tarea marcada como completada.");
    }

    public void eliminarCompletadas() {
        tareas.removeIf(Tarea::estaCompletada);
        System.out.println("🗑️ Tareas completadas eliminadas.");
    }

    public void guardarEnArchivo() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Tarea t : tareas) {
                writer.write(t.getDescripcion() + ";" + t.getEstado());
                writer.newLine();
            }
            System.out.println("💾 Tareas guardadas en archivo.");
        } catch (IOException e) {
            System.out.println("❌ Error al guardar el archivo: " + e.getMessage());
        }
    }

    private void cargarDesdeArchivo() {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes.length == 2) {
                    Tarea tarea = new Tarea(partes[0]);
                    if (Estado.valueOf(partes[1]).equals(Estado.COMPLETADA)) {
                        tarea.marcarCompletada();
                    }
                    tareas.add(tarea);
                }
            }
            System.out.println("📂 Tareas cargadas desde archivo.");
        } catch (IOException e) {
            System.out.println("❌ Error al leer el archivo: " + e.getMessage());
        }
    }
}
