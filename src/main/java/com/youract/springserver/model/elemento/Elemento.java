package com.youract.springserver.model.elemento;

import com.youract.springserver.model.admin.Amministratore;
import com.youract.springserver.model.elementodetails.ElementoDetails;
import com.youract.springserver.model.menusup.MenuSup;
import jakarta.persistence.*;

import javax.swing.text.Element;
import java.awt.*;
import java.util.Enumeration;
import java.util.Set;

@Entity
@Table(name = "elemento")
public class Elemento {


    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_elemento")
    private int idElemento;


    @Column(name = "nome_elemento")
    @Id
    private String nome;
    private Float prezzo;

    private String ingredienti;

    private String allergeni;
    private CategoriaPiatto categoria;

    private LinguaPiatto lingua;


    @ManyToOne
    @JoinColumn(name = "fk_menu",nullable = false)
    private MenuSup menuSup;


    public Elemento()
    {

    }



    public MenuSup getMenuSup() {
        return menuSup;
    }

    public void setMenuSup(MenuSup menuSup) {
        this.menuSup = menuSup;
    }




    public int getIdElemento() {
        return idElemento;
    }

    public void setIdElemento(int idElemento) {
        this.idElemento = idElemento;
    }


    public String getIngredienti() {
        return ingredienti;
    }

    public void setIngredienti(String ingredienti) {
        this.ingredienti = ingredienti;
    }

    public String getAllergeni() {
        return allergeni;
    }

    public void setAllergeni(String allergeni) {
        this.allergeni = allergeni;
    }

    public CategoriaPiatto getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaPiatto categoria) {
        this.categoria = categoria;
    }

    public LinguaPiatto getLingua() {
        return lingua;
    }

    public void setLingua(LinguaPiatto lingua) {
        this.lingua = lingua;
    }

    public Elemento(String nome, Float prezzo, String ingredienti, String allergeni, CategoriaPiatto categoria, LinguaPiatto lingua) {
        this.nome = nome;
        this.prezzo = prezzo;
        this.ingredienti = ingredienti;
        this.allergeni = allergeni;
        this.categoria = categoria;
       this.lingua = lingua;
    }

    @Override
    public String toString() {
        return "Elemento{" +
                "idElemento=" + idElemento +
                ", nome='" + nome + '\'' +
                ", prezzo=" + prezzo +
                ", ingredienti=" + ingredienti +
                ", allergeni=" + allergeni +
                ", categoria='" + categoria + '\'' +
                '}';
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Float getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(Float prezzo) {
        this.prezzo = prezzo;
    }






}
