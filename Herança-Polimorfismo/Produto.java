package Atividade07;

public class Produto {
    private String nome;
    private double precoBase;

    public Produto(){

    }
    public Produto(String nome, double precoBase){
        this.nome = nome;
        this.precoBase = precoBase;
    }
    public void exibirInformacoes() {
        System.out.println("Nome do produto: " + this.nome);
        System.out.println("Preço Base: R$ " + this.precoBase);
        System.out.println("Preço Final: R$ " + calcularPreco());
    }
    public double calcularPreco(){
        return this.precoBase;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }
}