package com.youract.springserver.model.avvisi;


import jakarta.persistence.*;

@Entity
@Table(name = "avvisi")
public class Avvisi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_avvisi")

    private int idAvvisi;
    private String titoloAvvisi;
    private String descrizioneAvvisi;

    private String dataAvvisi;



    public int getIdAvvisi() {
        return idAvvisi;
    }

    public void setIdAvvisi(int idAvvisi) {
        this.idAvvisi = idAvvisi;
    }

    public String getTitoloAvvisi() {
        return titoloAvvisi;
    }

    public void setTitoloAvvisi(String titoloAvvisi) {
        this.titoloAvvisi = titoloAvvisi;
    }

    public String getDescrizioneAvvisi() {
        return descrizioneAvvisi;
    }

    public void setDescrizioneAvvisi(String descrizioneAvvisi) {
        this.descrizioneAvvisi = descrizioneAvvisi;
    }

    public String getDataAvvisi() {
        return dataAvvisi;
    }

    public void setDataAvvisi(String dataAvvisi) {
        this.dataAvvisi = dataAvvisi;
    }

    @Override
    public String toString() {
        return "Avvisi{" +
                "idAvvisi=" + idAvvisi +
                ", titoloAvvisi='" + titoloAvvisi + '\'' +
                ", descrizioneAvvisi='" + descrizioneAvvisi + '\'' +
                ", dataAvvisi='" + dataAvvisi + '\'' +
                '}';
    }
}
