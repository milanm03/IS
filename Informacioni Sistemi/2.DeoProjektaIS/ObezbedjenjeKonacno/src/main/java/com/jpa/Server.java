package com.jpa;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "Server")
public class Server {
    @TableGenerator(name = "server_gen", table = "id_gen", pkColumnName = "gen_name", valueColumnName = "gen_val", allocationSize = 1, pkColumnValue = "server_gen")
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "server_gen")
    @Column(name = "idserver", updatable = false, nullable = false)
    private int idserver;

    @Column(name = "Naziv")
    private String naziv;

    @Column(name = "adresaServera")
    private String adresa;

    @OneToMany(mappedBy = "server", fetch = FetchType.EAGER)
    private List<Snimak> listaSnimaka;

    public Server() {}

    public Server(String naziv, String adresa) {
        this.naziv = naziv;
        this.adresa = adresa;
    }

    // Getteri i setteri
    public int getIdServer() {
        return idserver;
    }

    public void setIdServer(int idserver) {
        this.idserver = idserver;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresaServera) {
        this.adresa = adresaServera;
    }

    public List<Snimak> getListaSnimaka() {
        return listaSnimaka;
    }

    public void setListaSnimaka(List<Snimak> snimci) {
        this.listaSnimaka = snimci;
    }
}
