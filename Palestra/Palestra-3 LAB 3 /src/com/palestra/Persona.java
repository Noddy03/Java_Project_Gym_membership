package com.palestra;


public class Persona implements Comparable<Persona> {
    String nome, cf;
    int annoNascita;

    static final double TARIFFA_BASE = 1000.;
    static final int TH_SENIOR = 1968;
    static final double SCONTO_SENIOR = 0.35;

    public Persona(String nome, String cf, int annoNascita) {
        this.nome = nome;
        this.cf = cf;
        this.annoNascita = annoNascita;
    }
    public String getNome() {
        return nome;
    }
    public String getCf() {
        return cf;
    }
    public int getAnnoNascita() {
        return annoNascita;
    }
    @Override
    public String toString() {
        return  nome + " " + cf + " " + annoNascita;
    }
    public double getTariffa() {
        if(annoNascita < TH_SENIOR)
            return TARIFFA_BASE * (1-SCONTO_SENIOR);
        else
            return TARIFFA_BASE;
    }

    @Override
    public int compareTo(Persona o) {
        return nome.compareTo(o.nome);
    }
}
