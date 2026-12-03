package com.supptic.spamguard.model;

public class AnalyseRequest {

    private String texte;

    public AnalyseRequest(String texte) {
        this.texte = texte;
    }

    public String getTexte() {
        return texte;
    }
}