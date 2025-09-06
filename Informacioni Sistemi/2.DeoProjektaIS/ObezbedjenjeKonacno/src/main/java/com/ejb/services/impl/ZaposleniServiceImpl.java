package com.ejb.services.impl;

import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import com.jpa.*;
import com.ejb.services.*;

@Stateless
public class ZaposleniServiceImpl implements ZaposleniService {

    @PersistenceContext(unitName = "ObezbedjenjeApplication")
    private EntityManager em;

    public void addZaposleni(String ime, String prezime, String status, String lokacija, int objId) {
        Objekat obj = em.find(Objekat.class, objId);
        Zaposleni zap = new Zaposleni(obj, ime, prezime, status, lokacija);
        em.persist(zap);
    }

    public void updateZaposleni(int IdZaposlenog, String ime, String prezime, String status, String lokacija, int objId) {
        Objekat obj = em.find(Objekat.class, objId);
        Zaposleni zap = em.find(Zaposleni.class, IdZaposlenog);
        zap.setIme(ime);
        zap.setPrezime(prezime);
        zap.setStatus(status);
        zap.setLokacija(lokacija);
        zap.setObjekat(obj);
    }

    public void deleteZaposleni(int IdZaposlenog) {
        Zaposleni zap = em.find(Zaposleni.class, IdZaposlenog);
        if (zap != null) {
            em.remove(zap);
        }
    }

    public List<Zaposleni> listaZaposlenih() {
        return em.createQuery("SELECT z FROM Zaposleni z", Zaposleni.class).getResultList();
    }

    public Zaposleni getZaposleni(int Id) {
        return em.find(Zaposleni.class, Id);
    }

    public void ObavestiZaposlene(int objekatId) {
    	
        Objekat obj = em.find(Objekat.class, objekatId);
        if (obj != null) {
            for (Zaposleni zap : obj.getZaposleni()) {
                if ("teren".equals(zap.getStatus()) && obj.getStatus()) {
                    System.out.println("Zaposleni:");
                    System.out.println(zap.getIme());
                    System.out.println(zap.getPrezime());
                    System.out.println("Je uspesno obavesten");
                }
            }
        }
        System.out.println("Zaposleni koji su na terenu su obavesteni");
    }

    @Override
    public Zaposleni getZaposleniImePrezime(String ime, String prezime) {
        TypedQuery<Zaposleni> query = em.createQuery(
            "SELECT z FROM Zaposleni z WHERE z.ime = :ime AND z.prezime = :prezime", Zaposleni.class);
        query.setParameter("ime", ime);
        query.setParameter("prezime", prezime);
        List<Zaposleni> rezultat = query.getResultList();
        return rezultat.isEmpty() ? null : rezultat.get(0);
    }
}
