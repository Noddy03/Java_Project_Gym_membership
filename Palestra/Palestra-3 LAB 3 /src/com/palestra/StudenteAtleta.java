package com.palestra;

public class StudenteAtleta extends Studente implements IAtleta {
    String disciplina;
    Rilevanza rilevanza;

    public StudenteAtleta(String nome, String cf, int annoNascita, String universita, Laurea laurea, String disciplina, Rilevanza rilevanza) {
        super(nome, cf, annoNascita, universita, laurea);
        this.disciplina = disciplina;
        this.rilevanza = rilevanza;
    }

    @Override
    public String toString() {
        String tmp;
        if(rilevanza == Rilevanza.NAZIONALE)
            tmp = "nazionale";
        else
            tmp = "internazionale";
        return super.toString() + " " + disciplina + " " + tmp;
    }
    @Override
    public String getDisciplina() {
        return disciplina;
    }
    @Override
    public Rilevanza getRilevanza() {
        return rilevanza;
    }

    @Override
    public double getTariffa() {
        double tariffa;
        if(rilevanza == Rilevanza.NAZIONALE)
            tariffa = TARIFFA_BASE * (1-SCONTO_NAZIONALE);
        else
            tariffa = TARIFFA_BASE * (1-SCONTO_INTERNAZIONALE);

        return Math.min(super.getTariffa(), tariffa);
    }
}
