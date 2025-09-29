package ex5;

import java.util.Scanner;

public class PrincipalModelo4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        ServicoCalendario servico = new ServicoCalendario();
        
        System.out.print("Digite o número do dia da semana (0-6): ");
        int numeroDia = scanner.nextInt();
        
        String nomeDia = servico.encontrarNomeDoDia(numeroDia);
        
        System.out.println("Saída: \"" + nomeDia + "\"");
        
        scanner.close();
    }
}