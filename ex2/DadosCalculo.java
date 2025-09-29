package ex2;

public class DadosCalculo {
    private int numero1;
    private int numero2;
    private int resultado; 

    public DadosCalculo(int numero1, int numero2) {
        this.numero1 = numero1;
        this.numero2 = numero2;
    }
    
    public int getNumero1() {
        return numero1;
    }

    public int getNumero2() {
        return numero2;
    }

    public int getResultado() {
        return resultado;
    }
    
    public void setResultado(int resultado) {
        this.resultado = resultado;
    }
}