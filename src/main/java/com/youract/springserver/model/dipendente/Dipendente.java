package com.youract.springserver.model.dipendente;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.youract.springserver.model.admin.Amministratore;
import com.youract.springserver.model.attivita.Attivita;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "dipendente")
public class Dipendente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_dip")
    private int idDipendente;
    private String nomeDipendente;
    private String cognomeDipendente;
    private String passwordDipendente="1234";
    private String incaricoDipendente;

    private String attivitàDipendente;
    private String emailDipendente;
    private String telefonoDipendente;


    @ManyToOne
    @JoinColumn(name = "fk_admin",nullable = false)
    private Amministratore amministratore;








    public Dipendente()
    {

    }

    public Amministratore getAmministratore() {
        return amministratore;
    }

    public void setAmministratore(Amministratore amministratore) {
        this.amministratore = amministratore;
    }


    public Dipendente(String nomeDipendente, String cognomeDipendente, String passwordDipendente, String incaricoDipendente, String attivitàDipendente, String emailDipendente, String telefonoDipendente) {
        this.nomeDipendente = nomeDipendente;
        this.cognomeDipendente = cognomeDipendente;
        this.passwordDipendente = passwordDipendente;
        this.incaricoDipendente = incaricoDipendente;
        this.attivitàDipendente = attivitàDipendente;
        this.emailDipendente = emailDipendente;
        this.telefonoDipendente = telefonoDipendente;

    }

    @Override
    public String toString() {
        return "Dipendente{" +
                "idDipendente=" + idDipendente +
                ", nomeDipendente='" + nomeDipendente + '\'' +
                ", cognomeDipendente='" + cognomeDipendente + '\'' +
                ", passwordDipendente='" + passwordDipendente + '\'' +
                ", incaricoDipendente='" + incaricoDipendente + '\'' +
                ", attivitàDipendente='" + attivitàDipendente + '\'' +
                ", emailDipendente='" + emailDipendente + '\'' +
                ", telefonoDipendente='" + telefonoDipendente + '\'' +
                '}';
    }


    public int getIdDipendente() {
        return idDipendente;
    }

    public void setIdDipendente(int idDipendente) {
        this.idDipendente = idDipendente;
    }

    public String getNomeDipendente() {
        return nomeDipendente;
    }

    public void setNomeDipendente(String nomeDipendente) {
        this.nomeDipendente = nomeDipendente;
    }

    public String getCognomeDipendente() {
        return cognomeDipendente;
    }

    public void setCognomeDipendente(String cognomeDipendente) {
        this.cognomeDipendente = cognomeDipendente;
    }

    public String getPasswordDipendente() {
        return passwordDipendente;
    }

    public void setPasswordDipendente(String passwordDipendente) {
        this.passwordDipendente = passwordDipendente;
    }

    public String getIncaricoDipendente() {
        return incaricoDipendente;
    }

    public void setIncaricoDipendente(String incaricoDipendente) {
        this.incaricoDipendente = incaricoDipendente;
    }

    public String getEmailDipendente() {
        return emailDipendente;
    }

    public void setEmailDipendente(String emailDipendente) {
        this.emailDipendente = emailDipendente;
    }

    public String getTelefonoDipendente() {
        return telefonoDipendente;
    }

    public void setTelefonoDipendente(String telefonoDipendente) {
        this.telefonoDipendente = telefonoDipendente;
    }


    public String getAttivitàDipendente() {
        return attivitàDipendente;
    }

    public void setAttivitàDipendente(String attivitàDipendente) {
        this.attivitàDipendente = attivitàDipendente;
    }





}
