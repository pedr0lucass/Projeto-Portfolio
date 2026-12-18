package Atividade07;

public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();

        Hamburguer hamburguer1 = new Hamburguer("X tudo", 22.0, "Bovino", true);
        Hamburguer hamburguer2 = new Hamburguer("X Salada", 12.0, "Frango", false);

        Pizza pizza1 = new Pizza("Atividade07.Pizza Calabresa", 40.0, "Calabresa", "Grande");
        Pizza pizza2 = new Pizza("Atividade07.Pizza Musarela", 25.0, "Musarela", "Média");

        Bebida bebida1 = new Bebida("Refrigerante", 7.0, 2000, true);
        Bebida bebida2 = new Bebida("Suco", 3.0, 150, false);

        pedido.adicionarProduto(hamburguer1);
        pedido.adicionarProduto(hamburguer2);
        pedido.adicionarProduto(pizza1);
        pedido.adicionarProduto(pizza2);
        pedido.adicionarProduto(bebida1);
        pedido.adicionarProduto(bebida2);

        System.out.println("Produtos do pedido");
        pedido.listarProdutos();

        System.out.println("Total da compra: R$" + pedido.calcularTotal());
    }
}
