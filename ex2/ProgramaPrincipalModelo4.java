package ex2;

import java.util.Scanner;

public class ProgramaPrincipalModelo4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ServicoCalculo servico = new ServicoCalculo();

        System.out.print("Digite o primeiro número: ");
        int n1 = scanner.nextInt();

        System.out.print("Digite o segundo número: ");
        int n2 = scanner.nextInt();

        DadosCalculo dados = new DadosCalculo(n1, n2);

        servico.calcularSoma(dados);

        System.out.println(
            "A soma de " + dados.getNumero1() + 
            " + " + dados.getNumero2() + 
            " é " + dados.getResultado()
        );

        scanner.close();
    }
}