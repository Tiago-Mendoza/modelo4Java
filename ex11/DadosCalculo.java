package ex11;


public class DadosCalculo {
    private int numeroEntrada;
    private int resultadoSoma;

    public DadosCalculo(int numeroEntrada) {
        this.numeroEntrada = numeroEntrada;
    }

    public int getNumeroEntrada() {
        return numeroEntrada;
    }

    public int getResultadoSoma() {
        return resultadoSoma;
    }

    public void setResultadoSoma(int resultadoSoma) {
        this.resultadoSoma = resultadoSoma;
    }
}