package ex7;


public class AlunoServico {
    
    public void processarDadosAluno(Aluno aluno) {
        
        double n1 = aluno.getNota1();
        double n2 = aluno.getNota2();
        double n3 = aluno.getNota3();
        double media = (n1 + n2 + n3) / 3.0;
        
        aluno.setMedia(media);
        
        String situacao;
        if (media == 0) {
            situacao = "Desistente";
        } else if (media < 3) {
            situacao = "Reprovado";
        } else if (media < 6) {
            situacao = "Recuperação";
        } else if (media < 8) {
            situacao = "Aprovado";
        } else {
            situacao = "Aprovado com Sucesso";
        }
        
        aluno.setSituacao(situacao);
    }
}