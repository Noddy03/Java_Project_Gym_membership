package com.palestra;

public interface IAtleta {
    enum Rilevanza {NAZIONALE, INTERNAZIONALE}
    double SCONTO_NAZIONALE = 0.30;
    double SCONTO_INTERNAZIONALE = 0.50;

    String getDisciplina();
    Rilevanza getRilevanza();
}
