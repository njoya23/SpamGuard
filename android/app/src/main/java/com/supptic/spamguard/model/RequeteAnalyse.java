package com.supptic.spamguard.model;

import com.google.gson.annotations.SerializedName;

public class RequeteAnalyse {

    @SerializedName("texte")
    private String texte;

    public RequeteAnalyse(String texte) {
        this.texte = texte;
    }

    public String getTexte() {
        return texte;
    }
}