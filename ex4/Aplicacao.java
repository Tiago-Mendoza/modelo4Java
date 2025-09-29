package ex4;

import java.util.Locale;
import java.util.Scanner;

public class Aplicacao {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);
        ServicoDeCalculo servico = new ServicoDeCalculo();
        
        PedidoAcai meuPedido = new PedidoAcai();

        System.out.println("Digite as quantidades (pequeno, médio, grande):");
        meuPedido.setQuantidadePequeno(scanner.nextInt());
        meuPedido.setQuantidadeMedio(scanner.nextInt());
        meuPedido.setQuantidadeGrande(scanner.nextInt());

        double totalGeral = servico.calcularTotal(meuPedido);

        System.out.printf("Total à pagar é R$ %.1f%n", totalGeral);

        scanner.close();
    }
}