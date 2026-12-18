package Atividade07;

public class Hamburguer extends Produto {
    private String tipoCarne;
    private boolean possuiQueijo;


    public Hamburguer(){

    }
    public Hamburguer(String nome, double precoBase, String tipoCarne, boolean possuiQueijo) {
        super(nome, precoBase);
        this.tipoCarne = tipoCarne;
        this.possuiQueijo = possuiQueijo;

    }
    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Tipo de carne: " + this.tipoCarne);
        System.out.println("Possui queijo: " + this.possuiQueijo);
    }
    @Override
    public double calcularPreco() {
        if (this.possuiQueijo){
            return getPrecoBase() + 3.0;
        }else {
            return getPrecoBase();
        }
    }

    public String getTipoCarne() {
        return tipoCarne;
    }

    public void setTipoCarne(String tipoCarne) {
        this.tipoCarne = tipoCarne;
    }

    public boolean isPossuiQueijo() {
        return possuiQueijo;
    }

    public void setPossuiQueijo(boolean possuiQueijo) {
        this.possuiQueijo = possuiQueijo;
    }
}
