package com.gui.controllers;

import java.util.Collections;
import java.util.List;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import com.ejb.services.MasinaService;
import com.ejb.services.ServerService;
import com.jpa.Masina;
import com.jpa.Snimak;

@ManagedBean
@ViewScoped
public class MasinaController {

    private String lokacija;
    private Integer serverId;

    private int bid;
    private int uid;
    private String novaLokacija;
    private int noviServerId;
    private Integer selectedMasinaId;

    @EJB
    private MasinaService service;

    @EJB
    private ServerService serverService;

    public void addMasina() {
        service.addMasina(lokacija, serverId);
        lokacija = "";
        serverId = null;
    }

    public void deleteMasina() {
        if (selectedMasinaId != null) {
            service.deleteMasina(selectedMasinaId);
            selectedMasinaId = null;
        }
    }

    
    public String obrisiMasinuSaId(int id) {
        this.setSelectedMasinaId(id);
        this.deleteMasina();
        return null; 
    }

    public void updateMasina() {
        service.updateMasina(uid, novaLokacija, noviServerId);
    }

    public List<Masina> getMasine() {
        return service.listaMasina();
    }

    // Getteri i setteri
    public String getLokacija() { return lokacija; }
    public void setLokacija(String lokacija) { this.lokacija = lokacija; }

    public Integer getServerId() { return serverId; }
    public void setServerId(Integer serverId) { this.serverId = serverId; }

    public Integer getSelectedMasinaId() { return selectedMasinaId; }
    public void setSelectedMasinaId(Integer selectedMasinaId) { this.selectedMasinaId = selectedMasinaId; }

    public int getBid() { return bid; }
    public void setBid(int bid) { this.bid = bid; }

    public int getUid() { return uid; }
    public void setUid(int uid) { this.uid = uid; }

    public String getNovaLokacija() { return novaLokacija; }
    public void setNovaLokacija(String novaLokacija) { this.novaLokacija = novaLokacija; }

    public int getNoviServerId() { return noviServerId; }
    public void setNoviServerId(int noviServerId) { this.noviServerId = noviServerId; }
    public List<Snimak> getSnimciNaMasini() {
        if (selectedMasinaId != null) {
            Masina masina = service.getMasina(selectedMasinaId);
            if (masina != null) {
                return masina.getSnimci();
            }
        }
        return Collections.emptyList();
    }
    public String prikaziSnimke(int id) {
        this.selectedMasinaId = id;
        return null; 
    }


}
