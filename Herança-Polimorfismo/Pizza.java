package Atividade07;

public class Pizza extends Produto {
    private String sabor;
    private String tamanho;

    public Pizza() {

    }
    public Pizza(String nome, double precoBase, String sabor, String tamanho ) {
        super(nome, precoBase);
        this.sabor = sabor;
        this.tamanho = tamanho;
    }
    @Override
    public void exibirInformacoes(){
        System.out.println("Nome: " + this.sabor);
        System.out.println("Tamanho: " + this.tamanho);
    }
    @Override
    public double calcularPreco(){
        if (this.tamanho.equals("Média")){
            return getPrecoBase() + (getPrecoBase() * 0.10);
        }else{
            if (this.tamanho.equals("Grande")){
                return getPrecoBase() + (getPrecoBase() * 0.20);
            }else {
                return getPrecoBase();
            }
        }
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }
}
