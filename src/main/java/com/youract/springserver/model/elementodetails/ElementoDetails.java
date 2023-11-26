package com.youract.springserver.model.elementodetails;


import com.youract.springserver.model.conto.Conto;
import com.youract.springserver.model.elemento.CategoriaPiatto;
import com.youract.springserver.model.elemento.Elemento;
import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "elementodetails")
public class ElementoDetails{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_elementod")


    private int idElementod;
    private int quantita;
    private String note;
    private String tavolo;



    @ManyToOne
    @JoinColumn(name = "fk_elemento",referencedColumnName = "nome_elemento",nullable = false)
    private Elemento elem;

    public Elemento getElem() {
        return elem;
    }

    public void setElem(Elemento elem) {
        this.elem = elem;
    }

    public int getIdElementod() {
        return idElementod;
    }

    public void setIdElementod(int idElementod) {
        this.idElementod = idElementod;
    }




    public ElementoDetails()
    {

    }



    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getTavolo() {
        return tavolo;
    }

    public void setTavolo(String tavolo) {
        this.tavolo = tavolo;
    }

    @Override
    public String toString() {
        return "ElementoDetails{" +
                "id_elementod"+idElementod+
                ", quantita=" + quantita +
                ", note='" + note + '\'' +
                ", tavolo='" + tavolo + '\'' +
                "elem= "+elem+
                '}';
    }
}
