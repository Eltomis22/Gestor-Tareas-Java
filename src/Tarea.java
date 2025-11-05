public class Tarea {
    private String descripcion;
    private Estado estado;

    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.estado = Estado.PENDIENTE;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Estado getEstado() {
        return estado;
    }

    public void marcarCompletada() {
        this.estado = Estado.COMPLETADA;
    }

    public boolean estaCompletada() {
        return estado == Estado.COMPLETADA;
    }

    @Override
    public String toString() {
        return (estaCompletada() ? "[✔]" : "[ ]") + " " + descripcion;
    }
}
