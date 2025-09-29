package ex3;

public class CalculadoraService {

    public double calcularMedia(Notas notas) {
        double soma = notas.getNota1() + notas.getNota2() + notas.getNota3();
        return soma / 3.0;
    }
}