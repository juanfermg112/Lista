import java.util.IllegalFormatCodePointException;
import java.util.LinkedList;
import java.util.Queue;

public class Cola {
    private Queue<Pedido> colaPedidos;

    public Cola(){
        colaPedidos=new LinkedList();

    }

    public void encolar(Pedido dato){
        colaPedidos.add(dato);
    }

    public Pedido desencolar() throws Exception {
        if(colaPedidos.isEmpty())
            throw new Exception("No hay elementos en la cola");
        return colaPedidos.poll();
    }

    public Pedido frente() throws Exception {
        if (colaPedidos.isEmpty())
            throw new Exception("No hay elementos en la cola");
        return colaPedidos.peek();
    }

    public String listarElementos(){
        StringBuilder sb=new StringBuilder();
        for (Pedido orden: colaPedidos){
         sb.append(orden.toString());
        }

        return sb.toString().length()!=0?sb.toString():"No hay elementos";
    }
}
