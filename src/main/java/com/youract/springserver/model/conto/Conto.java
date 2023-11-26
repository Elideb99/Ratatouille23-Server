package com.youract.springserver.model.conto;

import com.youract.springserver.model.elementodetails.ElementoDetails;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "conto")
public class Conto  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_conto")
    private int idConto;
    private float contototale;
    private String dataconto;



    public String getDataconto() {
        return dataconto;
    }

    public void setDataconto(String dataconto) {
        this.dataconto = dataconto;
    }


    public int getIdConto() {
        return idConto;
    }

    public void setIdConto(int idConto) {
        this.idConto = idConto;
    }

    public float getContototale() {
        return contototale;
    }

    public void setContototale(float contototale) {
        this.contototale = contototale;
    }
}
