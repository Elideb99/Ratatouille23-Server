package com.youract.springserver.model.admin;

import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.core.JsonToken;
import com.youract.springserver.model.attivita.Attivita;
import com.youract.springserver.model.dipendente.Dipendente;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import jdk.jfr.Name;
import lombok.*;
import org.springframework.context.annotation.Lazy;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@Getter @Setter @ToString
@Entity
@Table(name = "amministratore")
public class Amministratore {
    @Id
    @JsonIgnore
    @Column(name = "id_admin")
    private int idAdmin=1;

    private String nomeAdmin;

    private String cognomeAdmin;

    private String emailAdmin;

    private String telefonoAdmin;


    @Column(name = "username_admin")
    private String usernameAdmin;

    private String passwordAdmin;

    private String confermapasswordAdmin;




    @OneToMany(mappedBy = "amministratore",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private Set<Dipendente> dipendenti;

    @OneToMany(mappedBy = "amministratore",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private Set<Attivita> attivitas;



   public Amministratore(String nomeAdmin, String cognomeAdmin, String emailAdmin, String telefonoAdmin, String usernameAdmin, String passwordAdmin, String confermapasswordAdmin) {
        this.nomeAdmin = nomeAdmin;
        this.cognomeAdmin = cognomeAdmin;
        this.emailAdmin = emailAdmin;
        this.telefonoAdmin = telefonoAdmin;
        this.usernameAdmin = usernameAdmin;
        this.passwordAdmin = passwordAdmin;
        this.confermapasswordAdmin = confermapasswordAdmin;


    }

    public Amministratore()
    {

    }



    public int getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(int idAdmin) {
        this.idAdmin = idAdmin;
    }

    public String getNomeAdmin() {
        return nomeAdmin;
    }

    public void setNomeAdmin(String nomeAdmin) {
        this.nomeAdmin = nomeAdmin;
    }

    public String getCognomeAdmin() {
        return cognomeAdmin;
    }

    public void setCognomeAdmin(String cognomeAdmin) {
        this.cognomeAdmin = cognomeAdmin;
    }

    public String getEmailAdmin() {
        return emailAdmin;
    }

    public void setEmailAdmin(String emailAdmin) {
        this.emailAdmin = emailAdmin;
    }

    public String getTelefonoAdmin() {
        return telefonoAdmin;
    }

    public void setTelefonoAdmin(String telefonoAdmin) {
        this.telefonoAdmin = telefonoAdmin;
    }

    public String getUsernameAdmin() {
        return usernameAdmin;
    }

    public void setUsernameAdmin(String usernameAdmin) {
        this.usernameAdmin = usernameAdmin;
    }

    public String getPasswordAdmin() {
        return passwordAdmin;
    }

    public void setPasswordAdmin(String passwordAdmin) {
        this.passwordAdmin = passwordAdmin;
    }

    public String getConfermapasswordAdmin() {
        return confermapasswordAdmin;
    }

    public void setConfermapasswordAdmin(String confermapasswordAdmin) {
        this.confermapasswordAdmin = confermapasswordAdmin;
    }





    @Override
    public String toString() {
        return "Amministratore{" +
                "idAdmin=" + idAdmin +
                ", nomeAdmin='" + nomeAdmin + '\'' +
                ", cognomeAdmin='" + cognomeAdmin + '\'' +
                ", emailAdmin='" + emailAdmin + '\'' +
                ", telefonoAdmin='" + telefonoAdmin + '\'' +
                ", usernameAdmin='" + usernameAdmin + '\'' +
                ", passwordAdmin='" + passwordAdmin + '\'' +
                ", confermapasswordAdmin='" + confermapasswordAdmin + '\'' +
                '}';
    }
}
