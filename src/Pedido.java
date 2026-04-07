import java.time.LocalDateTime;

public class Pedido {

    private String numero;
    private String descripcion;
    private LocalDateTime fecha;
    private int cantidad;

    // 🔹 Constructor (clave para usarlo con la cola)
    public Pedido(String numero, String descripcion, LocalDateTime fecha, int cantidad) {
        this.numero = numero;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.cantidad = cantidad;
    }

    public String getNumero() {
        return numero;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public int getCantidad() {
        return cantidad;
    }

    // 🔹 Importante porque la cola lo usa para mostrar
    @Override
    public String toString() {
        return "Pedido [numero=" + numero +
                ", descripcion=" + descripcion +
                ", fecha=" + fecha +
                ", cantidad=" + cantidad + "]";
    }
}