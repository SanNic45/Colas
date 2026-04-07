import java.util.Queue;
import java.util.LinkedList;

public class Cola {

    private Queue<Pedido> colaPedidos;

    public Cola() {
        colaPedidos = new LinkedList<>();
    }

    public void encolar(Pedido dato) {
        colaPedidos.offer(dato);
    }

    public Pedido desencolar() throws Exception {
        if (colaPedidos.isEmpty()) {
            throw new Exception("No hay elementos en la cola");
        }
        return colaPedidos.poll();
    }

    public Pedido frente() throws Exception {
        if (colaPedidos.isEmpty()) {
            throw new Exception("Cola sin elementos");
        }
        return colaPedidos.peek();
    }

    public String listarElementos() {
        StringBuilder sb = new StringBuilder();

        for (Pedido orden : colaPedidos) {
            sb.append(orden.toString()).append("\n");
        }

        return sb.length() != 0 ? sb.toString() : "No hay elementos";
    }
}