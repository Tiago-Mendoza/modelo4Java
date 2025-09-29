package ex6;
import java.util.Scanner;
import java.util.Locale;

public class Modelo4_Main {
    
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Informe o tipo do ingresso (Meia ou Inteira): ");
        String tipo = scanner.nextLine();
        
        System.out.print("Informe a quantidade de ingressos: ");
        int qtd = scanner.nextInt();
        
        Pedido meuPedido = new Pedido(tipo, qtd);
        
        CalculadoraIngresso calculadora = new CalculadoraIngresso();
        double totalAPagar = calculadora.calcularTotal(meuPedido);
        
        if (totalAPagar > 0) {
            System.out.printf("O total a pagar é R$ %.2f\n", totalAPagar);
        } else {
            System.out.println("Tipo de ingresso inválido!");
        }
        
        scanner.close();
    }
}