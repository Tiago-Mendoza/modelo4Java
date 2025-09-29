package ex7;

import java.util.Scanner;
import java.util.Locale;

public class AppM4 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);
        AlunoServico servico = new AlunoServico();

        System.out.println("Digite a primeira nota:");
        double nota1 = scanner.nextDouble();
        System.out.println("Digite a segunda nota:");
        double nota2 = scanner.nextDouble();
        System.out.println("Digite a terceira nota:");
        double nota3 = scanner.nextDouble();

        Aluno aluno = new Aluno(nota1, nota2, nota3);
        
        servico.processarDadosAluno(aluno);

        System.out.println("\n--- Resultado ---");
        System.out.printf("A média do aluno é %.1f\n", aluno.getMedia());
        System.out.println("Situação: " + aluno.getSituacao());

        scanner.close();
    }
}