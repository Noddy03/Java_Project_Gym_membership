package com.palestra;

public class Atleta extends Persona implements IAtleta {

    protected String disciplina;
    protected Rilevanza rilevanza;
    @Override
    public String getDisciplina() {
        return disciplina;
    }
    @Override
    public Rilevanza getRilevanza() {
        return rilevanza;
    }
    public Atleta(String nome, String cf, int annoNascita, String disciplina, Rilevanza rilevanza) {
        super(nome, cf, annoNascita);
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
    public double getTariffa() {
        double tariffa;
        if(rilevanza == Rilevanza.NAZIONALE)
            tariffa = TARIFFA_BASE * (1-SCONTO_NAZIONALE);
        else
            tariffa = TARIFFA_BASE * (1-SCONTO_INTERNAZIONALE);

        return Math.min(super.getTariffa(), tariffa);
    }
}
