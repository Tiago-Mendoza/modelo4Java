package ex9;


public class Candidato {
    private double nota;
    private double notaCorteVestibular;
    private double notaMinimaVestibular;

    public Candidato(double nota, double notaCorte, double notaMinima) {
        this.nota = nota;
        this.notaCorteVestibular = notaCorte;
        this.notaMinimaVestibular = notaMinima;
    }

    public double getNota() {
        return nota;
    }

    public double getNotaCorteVestibular() {
        return notaCorteVestibular;
    }

    public double getNotaMinimaVestibular() {
        return notaMinimaVestibular;
    }
}