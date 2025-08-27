package Exercicio4;

import java.util.ArrayList;

public class Pedido {
    private ArrayList<ItemPedido> itens;

    public Pedido() {
        this.itens = new ArrayList<>();
    }

    // Classe interna ItemPedido
    private class ItemPedido {
        private String produto;
        private int quantidade;
        private double precoUnitario;

        public ItemPedido(String produto, int quantidade, double precoUnitario) {
            this.produto = produto;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
        }

        public double subtotal() {
            return quantidade * precoUnitario;
        }

        public String getProduto() {
            return produto;
        }
    }

    // Adiciona item ao pedido
    public void adicionarItem(String produto, int quantidade, double precoUnitario) {
        itens.add(new ItemPedido(produto, quantidade, precoUnitario));
    }

    // Remove item com base no nome do produto
    public void removerItem(String produto) {
        itens.removeIf(item -> item.getProduto().equalsIgnoreCase(produto));
    }

    // Calcula o valor total do pedido
    public double valorTotal() {
        double total = 0.0;
        for (ItemPedido item : itens) {
            total += item.subtotal();
        }
        return total;
    }
}
