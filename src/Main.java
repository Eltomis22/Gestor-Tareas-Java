
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorTareas gestor = new GestorTareas();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- GESTOR DE TAREAS ---");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Listar tareas");
            System.out.println("3. Marcar tarea como completada");
            System.out.println("4. Eliminar tareas completadas");
            System.out.println("5. Guardar y salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la descripción de la tarea: ");
                    String desc = sc.nextLine();
                    gestor.agregarTarea(desc);
                    break;
                case 2:
                    gestor.listarTareas();
                    break;
                case 3:
                    gestor.listarTareas();
                    System.out.print("Número de tarea a marcar: ");
                    int num = sc.nextInt();
                    gestor.marcarCompletada(num);
                    break;
                case 4:
                    gestor.eliminarCompletadas();
                    break;
                case 5:
                    gestor.guardarEnArchivo();
                    System.out.println("👋 Saliendo del sistema...");
                    break;
                default:
                    System.out.println("ERROR Opción inválida.");
            }
        } while (opcion != 5);

        sc.close();
    }
}
