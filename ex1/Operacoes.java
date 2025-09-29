package ex1;

public class Operacoes {

    public void calcularEArmazenarDobro(DadosNumero dados) {
        int entrada = dados.getNumeroEntrada();
        int resultado = entrada * 2;
        dados.setResultadoDobro(resultado);
    }
}