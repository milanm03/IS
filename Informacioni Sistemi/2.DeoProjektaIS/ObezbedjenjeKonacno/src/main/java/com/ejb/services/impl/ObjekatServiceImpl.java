package com.ejb.services.impl;

import java.util.List;


import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import javax.persistence.PersistenceContext;

import com.jpa.*;
import com.ejb.services.*;
@Stateless
public class ObjekatServiceImpl implements ObjekatService {

    @PersistenceContext(unitName = "ObezbedjenjeApplication")
    private EntityManager em;

    public void addObjekat(String naziv, String adresa, String brojTelefona, boolean status, int masinaId) {
        Masina mas = em.find(Masina.class, masinaId);
        Objekat objekat = new Objekat(naziv, adresa, brojTelefona, status, mas);
        em.persist(objekat);
    }

    public void updateObjekat(int IdObjekta, String naziv, String adresa, String brojTelefona, boolean status, int masinaId) {
        Masina mas = em.find(Masina.class, masinaId);
        Objekat objekat = em.find(Objekat.class, IdObjekta);
        objekat.setAdresa(adresa);
        objekat.setBrojTelefona(brojTelefona);
        objekat.setNaziv(naziv);
        objekat.setStatus(status);
        objekat.setMasina(mas);
        em.merge(objekat);
    }

    public void deleteObjekat(int IdObjekta) {
        Objekat objekat = em.find(Objekat.class, IdObjekta);
        if (objekat != null) {
            em.remove(objekat);
        }
    }

    public List<Objekat> listaObjekata() {
        return em.createQuery("SELECT o FROM Objekat o", Objekat.class).getResultList();
    }

    public Objekat GetObjekat(int Id) {
        return em.find(Objekat.class, Id);
    }

    public Objekat GetObjekatIme(String Ime) {
        List<Objekat> objekti = em.createQuery("SELECT o FROM Objekat o WHERE o.naziv = :ime", Objekat.class)
                                  .setParameter("ime", Ime)
                                  .getResultList();
        return objekti.isEmpty() ? null : objekti.get(0);
    }

    @Override
    public List<Zaposleni> listaZaposlenih(int idObjekat) {
        return em.createQuery("SELECT z FROM Zaposleni z WHERE z.objekat.idobjekat = :id", Zaposleni.class)
                 .setParameter("id", idObjekat)
                 .getResultList();
    }
}
