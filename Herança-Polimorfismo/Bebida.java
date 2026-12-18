package Atividade07;

public class Bebida extends Produto {
    private int volume;
    private boolean gelada;

    public Bebida() {

    }
    public Bebida(String nome, double precoBase, int volume, boolean gelada) {
        super(nome, precoBase);
        this.volume = volume;
        this.gelada = gelada;
    }
    @Override
    public void exibirInformacoes(){
        super.exibirInformacoes();
        System.out.println("Volume: " + this.volume + "ml");
        System.out.println("Gelada: " + this.gelada);

    }
    @Override
    public double calcularPreco(){
        if(this.gelada){
            return getPrecoBase() + 2.0;
        }else {
            return getPrecoBase();
        }
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public boolean isGelada() {
        return gelada;
    }

    public void setGelada(boolean gelada) {
        this.gelada = gelada;
    }
}
