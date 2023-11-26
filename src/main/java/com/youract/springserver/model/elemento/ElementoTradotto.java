package com.youract.springserver.model.elemento;

public class ElementoTradotto {

    private String nome;
    private String ingredienti;
    private String categoriaPiatto;


    public String getCategoriaPiatto() {
        return categoriaPiatto;
    }

    public void setCategoriaPiatto(String categoriaPiatto) {
        this.categoriaPiatto = categoriaPiatto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getIngredienti() {
        return ingredienti;
    }

    public void setIngredienti(String ingredienti) {
        this.ingredienti = ingredienti;
    }
}
