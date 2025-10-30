package com.palestra;

public class Studente extends Persona {

    public enum Laurea {LT, LM}

    final static double SCONTO_LT = 0.40;
    final static double SCONTO_LM = 0.20;

    protected String universita;
    protected Laurea laurea;

    public Studente(String nome, String cf, int annoNascita, String universita, Laurea laurea) {
        super(nome, cf, annoNascita);
        this.universita = universita;
        this.laurea = laurea;
    }

    @Override
    public String toString() {
        return super.toString() + " " + universita + " " + laurea;
    }
    public String getUniversita() {
        return universita;
    }
    public Laurea getLaurea() {
        return laurea;
    }

    @Override
    public double getTariffa() {
        double tariffa;
        if(laurea == Laurea.LT)
            tariffa = TARIFFA_BASE * (1- SCONTO_LT);
        else
            tariffa = TARIFFA_BASE * (1- SCONTO_LM);

        return Math.min(super.getTariffa(), tariffa);
   }

}
