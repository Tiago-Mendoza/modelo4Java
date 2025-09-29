package ex1;
import java.util.Scanner;

public class PrincipalV4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        DadosNumero dados = new DadosNumero();
        Operacoes operacoes = new Operacoes();

        System.out.print("Digite um número: ");
        int numeroLido = scanner.nextInt();

        dados.setNumeroEntrada(numeroLido);

        operacoes.calcularEArmazenarDobro(dados);

        System.out.println(
            "O dobro de " + dados.getNumeroEntrada() + " é " + dados.getResultadoDobro()
        );

        scanner.close();
    }
}