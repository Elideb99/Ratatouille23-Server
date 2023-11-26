package com.youract.springserver.model.menusup;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.youract.springserver.model.dipendente.Dipendente;
import com.youract.springserver.model.elemento.Elemento;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;


@Entity
@Table(name = "menusup")
public class MenuSup {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_menu")
    private int idMenu;

    @Column(name = "nome_menu")
    private String nomeMenu;

   @OneToMany(mappedBy = "menuSup",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private Set<Elemento> elementi;




    public MenuSup(int idMenu, String nomeMenu) {
        this.idMenu = idMenu;
        this.nomeMenu = nomeMenu;
    }

    public int getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(int idMenu) {
        this.idMenu = idMenu;
    }

    public String getNomeMenu() {
        return nomeMenu;
    }

    public void setNomeMenu(String nomeMenu) {
        this.nomeMenu = nomeMenu;
    }

    public MenuSup(String nomemenu) {
        this.nomeMenu = nomeMenu;
    }

    public MenuSup()
    {

    }



    @Override
    public String toString() {
        return "MenuSup{" +
                "idMenu=" + idMenu +
                ", nomeMenu='" + nomeMenu + '\'' +
                '}';
    }
}
