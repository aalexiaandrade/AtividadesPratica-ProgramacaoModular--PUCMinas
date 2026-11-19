import java.util.ArrayList;
import java.util.Iterator;

public class ListaPedidos {
    ArrayList<Pedido> pedidos = new ArrayList<>();

    public void cadastrarPedido(Pedido pedido) {
        pedidos.add(pedido);
        System.out.println("Pedido cadastrado.");
    }

    public void alterarStatusPedido(int id, StatusPedido status) throws PedidoInvalidoException {
        for (Pedido pedido : pedidos) {
            if (pedido.getId() == id) {
                if (pedido.getStatus() == StatusPedido.ENTREGUE) {
                    throw new PedidoInvalidoException("O pedido consta como entregue, não sendo possível realizar o cancelamento.");
                } else {
                    pedido.setStatus(status);
                    System.out.println("Status alterado com sucesso!");
                }
                break;
            }
            break;
        }
    }

    public void removerCancelados() {
        Iterator<Pedido> it = pedidos.iterator();

        while (it.hasNext()) {
            Pedido pedido = it.next();

            if (pedido.getStatus() == StatusPedido.CANCELADO) {
                it.remove();
            }
        }
        System.out.println("Pedidos com status cancelados foram removidos com sucesso.");
    }

    public void exibirLista(){
        System.out.println("----------------- PEDIDOS -----------------");
        for (Pedido pedido : pedidos){
            if (pedido.getStatus() != StatusPedido.CANCELADO){
                System.out.println("|ID: "+ pedido.getId() +
                        "| Cliente: " + pedido.getNomeCliente() +
                        "| Status: " + pedido.getStatus() +
                        "| Valor: " + pedido.getValor());
            }
        }
    }

    public void pedidosEntregraveis(){
        System.out.println("----------------- PEDIDOS ENTREGAVEIS -----------------");
        for (Pedido pedido : pedidos){
            if (pedido.getCategoria() != Categoria.ALIMENTO){
                System.out.println("|ID: "+ pedido.getId() +
                        "| Cliente: " + pedido.getNomeCliente() +
                        "| Status: " + pedido.getStatus() +
                        "| Valor: " + pedido.getValor());
            }
        }
    }
}
