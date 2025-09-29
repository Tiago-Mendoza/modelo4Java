package ex10;

import java.util.Scanner;

public class Programa {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Contador meuContador = new Contador();

        System.out.println("Digite o número final (maior):");
        int fim = scanner.nextInt();

        System.out.println("Digite o número inicial (menor):");
        int inicio = scanner.nextInt();

        IntervaloNumerico intervalo = new IntervaloNumerico(fim, inicio);

        meuContador.executarContagem(intervalo);

        scanner.close();
    }
}