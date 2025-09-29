package ex10;

public class Contador {

    public void executarContagem(IntervaloNumerico intervalo) {
        System.out.println("\nIniciando a contagem:");

        for (int i = intervalo.getFim(); i >= intervalo.getInicio(); i--) {
            System.out.println(i);
        }
    }
}