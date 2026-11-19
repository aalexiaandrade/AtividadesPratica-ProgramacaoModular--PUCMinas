import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);



        int escolha = 0;
        int codigo = 0;

        while(escolha != 7){
            System.out.println("----------------- GERENCIADOR PEDIDOS -----------------");
            System.out.println("| 1 - Cadastrar pedido" +
                    "\n | 2 - Alterar status de um pedido" +
                    "\n | 3 - Processar pedido" +
                    "\n | 4 - Remover cancelados" +
                    "\n | 5 - Exibir lista de pedidos" +
                    "\n | 6 - Exibir pedidos entregaveis" +
                    "\n | 7 - Encerrar");

            escolha = sc.nextInt();

            switch (escolha){
                case(1):
                    codigo++;
                    System.out.println("Nome do cliente: ");
                    String cliente = sc.next();
                    System.out.println("Valor: ");
                    double valor = sc.nextDouble();
                    System.out.println("Categoria: ");
                    String categoria = sc.next();
                    if(categoria.equalsIgnoreCase("ALIMENTO")){
                        PedidoAlimento pa = new PedidoAlimento(codigo, cliente, valor, StatusPedido.PENDENTE, Categoria.ALIMENTO);
                    }
                    if(categoria.equalsIgnoreCase("ROUPA")){
                        PedidoRoupa pr = new PedidoRoupa(codigo, cliente, valor, StatusPedido.PENDENTE, Categoria.ROUPA);
                    }
                    if(categoria.equalsIgnoreCase("ELETRONICO")){
                        PedidoEletronico pa = new PedidoEletronico(codigo, cliente, valor, StatusPedido.PENDENTE, Categoria.ELETRONICO);
                    }
                    break;

                case(2):
                    System.out.println("ID: ");
                    int id = sc.nextInt();
                    System.out.println("Status: ");
                    String status = sc.next();
                    if(status.equalsIgnoreCase("PENDENTE")){
                        PedidoAlimento pa = new PedidoAlimento(codigo, cliente, valor, StatusPedido.PENDENTE, Categoria.ALIMENTO);
                    }
                    if(categoria.equalsIgnoreCase("ROUPA")){
                        PedidoRoupa pr = new PedidoRoupa(codigo, cliente, valor, StatusPedido.PENDENTE, Categoria.ROUPA);
                    }
                    if(categoria.equalsIgnoreCase("ELETRONICO")){
                        PedidoEletronico pa = new PedidoEletronico(codigo, cliente, valor, StatusPedido.PENDENTE, Categoria.ELETRONICO);
                    }

                    break;

                case(3):

                    break;

                case(4):

                    break;

                case(5):

                    break;

                case(6):

                    break;

                case(7):

                    break;
            }
        }
    }
}