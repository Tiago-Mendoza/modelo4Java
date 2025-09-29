package ex11;

public class ServicoDeCalculo {

    public void executarSoma(DadosCalculo dados) {
        int limite = dados.getNumeroEntrada();
        int soma = 0;
        for (int i = 1; i <= limite; i++) {
            soma += i;
        }
        dados.setResultadoSoma(soma);
    }
}