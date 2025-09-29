package ex2;

public class ServicoCalculo {

    public void calcularSoma(DadosCalculo dados) {
        int n1 = dados.getNumero1();
        int n2 = dados.getNumero2();
        int soma = n1 + n2;
        dados.setResultado(soma); 
    }
}