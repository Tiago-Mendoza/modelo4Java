package ex4;

public class ServicoDeCalculo {
    final double PRECO_PEQUENO = 13.50;
    final double PRECO_MEDIO = 15.00;
    final double PRECO_GRANDE = 17.50;

    public double calcularTotal(PedidoAcai pedido) {
        double total = (pedido.getQuantidadePequeno() * PRECO_PEQUENO) +
                       (pedido.getQuantidadeMedio() * PRECO_MEDIO) +
                       (pedido.getQuantidadeGrande() * PRECO_GRANDE);
        return total;
    }
}