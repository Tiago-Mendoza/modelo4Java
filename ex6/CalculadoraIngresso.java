package ex6;


public class CalculadoraIngresso {
    
    private final double PRECO_INTEIRA = 28.50;
    
  
    public double calcularTotal(Pedido pedido) {
        String tipo = pedido.getTipoIngresso();
        int qtd = pedido.getQuantidade();
        
        if (tipo.equalsIgnoreCase("Inteira")) {
            return PRECO_INTEIRA * qtd;
        } else if (tipo.equalsIgnoreCase("Meia")) {
            return (PRECO_INTEIRA / 2) * qtd;
        } else {
            return 0.0;
        }
    }
}