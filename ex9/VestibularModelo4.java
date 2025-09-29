package ex9;

public class VestibularModelo4 {

    public static void main(String[] args) {
        Candidato candidato = new Candidato(8.1, 7.5, 8.0);

        VerificadorSituacao verificador = new VerificadorSituacao();

        String situacao = verificador.checar(candidato);

        System.out.println(situacao); 
    }
}