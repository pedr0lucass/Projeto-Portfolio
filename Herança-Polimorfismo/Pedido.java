package Atividade07;

import java.util.ArrayList;

public class Pedido {
    private ArrayList<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(Produto produto) {
        this.produtos.add(produto);
    }
    public void listarProdutos() {
        for (Produto produto : this.produtos) {
            produto.exibirInformacoes();
            System.out.println();
        }
    }
    public double calcularTotal() {
        double total = 0;
        for (Produto produto : this.produtos) {
            total = total + produto.calcularPreco();
        }
        return total;
    }
}
