package ex11;

import java.util.Scanner;

public class Aplicacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        ServicoDeCalculo servico = new ServicoDeCalculo();

        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();

        DadosCalculo dados = new DadosCalculo(numero);
        
        servico.executarSoma(dados);

        System.out.println("A soma dos números de 1 a " + dados.getNumeroEntrada() + " é " + dados.getResultadoSoma());
        
        scanner.close();
    }
}