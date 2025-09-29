package ex3;

import java.util.Scanner;
import java.util.Locale;

public class SistemaEscolar {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);
        
        CalculadoraService service = new CalculadoraService();

        System.out.println("Digite as três notas:");
        double n1 = scanner.nextDouble();
        double n2 = scanner.nextDouble();
        double n3 = scanner.nextDouble();

        Notas notasDoAluno = new Notas(n1, n2, n3);

        double media = service.calcularMedia(notasDoAluno);

        System.out.printf("A média é %.1f%n", media);
        
        scanner.close();
    }
}