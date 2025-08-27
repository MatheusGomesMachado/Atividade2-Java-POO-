package Exercicio4;

public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();

        // Adicionando 3 itens
        pedido.adicionarItem("Notebook", 1, 3000.00);
        pedido.adicionarItem("Mouse", 2, 50.00);
        pedido.adicionarItem("Teclado", 1, 120.00);

        // Removendo 1 item
        pedido.removerItem("Mouse");

        // Exibindo valor total
        System.out.printf("Valor total do pedido: R$ %.2f%n", pedido.valorTotal());
    }
}
