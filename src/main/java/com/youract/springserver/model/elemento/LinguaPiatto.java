package com.youract.springserver.model.elemento;

public enum LinguaPiatto {

    ITALIANO("Italiano"),
    INGLESE("Inglese");

    public String getLingua() {
        return lingua;
    }

    private final String lingua;

    LinguaPiatto(String lingua)
    {
        this.lingua=lingua;
    }
}
