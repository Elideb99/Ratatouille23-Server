package com.youract.springserver.model.attivita;


import com.youract.springserver.model.admin.Amministratore;
import com.youract.springserver.model.dipendente.Dipendente;
import jakarta.persistence.*;

import java.util.List;


@Entity
@Table(name="attivita")
public class Attivita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_attivita")
    private int idAttivita;


    private String nomeAttivita;
    private String indirizzoAttivita;
    private String cittaAttivita;
    private String telefonoAttivita;
    private String tipoAttivita;

    private String imageUri;

    public String getImageUri() {
        return imageUri;
    }

    public void setImageUri(String imageUri) {
        this.imageUri = imageUri;
    }



    @ManyToOne
    @JoinColumn(name = "amministratore_fk",nullable = false)
    private Amministratore amministratore;

    public Amministratore getAmministratore() {
        return amministratore;
    }

    public void setAmministratore(Amministratore amministratore) {
        this.amministratore = amministratore;
    }

    public Attivita()
    {

    }










    @Override
    public String toString(){
        return "Attivita {" +
                "idAttivita="+ idAttivita +
                ",nomeAttivita="+ nomeAttivita + '\'' +
                ",indirizzoAttivita="+ indirizzoAttivita + '\'' +
                ",cittaAttivita="+ cittaAttivita + '\'' +
                ",telefonoAttivita="+ telefonoAttivita + '\'' +
                ",tipoAttivita="+ tipoAttivita +'\'' +
                ",imageUri="+ imageUri +'\'' +

                '}';
    }

    //GETTER/SETTER
    public int getIdAttivita() {
        return idAttivita;
    }

    public void setIdAttivita(int idAttivita) {
        this.idAttivita = idAttivita;
    }
    public String getNomeAttivita() {
        return nomeAttivita;
    }

    public void setNomeAttivita(String nomeAttivita) {
        this.nomeAttivita = nomeAttivita;
    }

    public String getIndirizzoAttivita() {
        return indirizzoAttivita;
    }

    public void setIndirizzoAttivita(String indirizzoAttivita) {
        this.indirizzoAttivita = indirizzoAttivita;
    }



    public String getCittaAttivita() {
        return cittaAttivita;
    }
    public void setCittaAttivita(String cittaAttivita) {
        this.cittaAttivita = cittaAttivita;
    }
    public String getTelefonoAttivita() {
        return telefonoAttivita;
    }

    public void setTelefonoAttivita(String telefonoAttivita) {
        this.telefonoAttivita = telefonoAttivita;
    }

    public String getTipoAttivita() {
        return tipoAttivita;
    }

    public void setTipoAttivita(String tipoAttivita) {
        this.tipoAttivita = tipoAttivita;
    }


}
