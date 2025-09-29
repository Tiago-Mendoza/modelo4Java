package ex6;


public class Pedido {
    private String tipoIngresso;
    private int quantidade;
    
    public Pedido(String tipoIngresso, int quantidade) {
        this.tipoIngresso = tipoIngresso;
        this.quantidade = quantidade;
    }
    
    public String getTipoIngresso() {
        return tipoIngresso;
    }
    
    public int getQuantidade() {
        return quantidade;
    }
}