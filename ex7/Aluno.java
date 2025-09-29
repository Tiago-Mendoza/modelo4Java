package ex7;


public class Aluno {
    private double nota1;
    private double nota2;
    private double nota3;
    private double media;
    private String situacao;

    public Aluno(double nota1, double nota2, double nota3) {
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public double getNota1() { return nota1; }
    public double getNota2() { return nota2; }
    public double getNota3() { return nota3; }
    
    public double getMedia() { return media; }
    public void setMedia(double media) { this.media = media; }

    public String getSituacao() { return situacao; }
    public void setSituacao(String situacao) { this.situacao = situacao; }
}