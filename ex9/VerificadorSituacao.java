package ex9;

public class VerificadorSituacao {

    public String checar(Candidato candidato) {

        if (candidato.getNota() >= candidato.getNotaMinimaVestibular()) {
            return "Candidato aprovado";
        } else if (candidato.getNota() < candidato.getNotaCorteVestibular()) {
            return "Candidato não passou";
        } else {
            return "Candidato está na lista de espera";
        }
    }
}